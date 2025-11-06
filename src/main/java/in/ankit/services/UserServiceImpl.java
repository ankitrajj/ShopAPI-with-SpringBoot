package in.ankit.services;


import org.springframework.beans.BeanUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.ankit.dto.RefreshTokenDTO;
import in.ankit.dto.UpdateUserDTO;
import in.ankit.dto.UserDTO;
import in.ankit.exceptions.DataNotFoundException;
import in.ankit.exceptions.PermissionDenyException;
import in.ankit.exceptions.TranslateMessages;
import in.ankit.mapper.UserMapper;
import in.ankit.models.Role;
import in.ankit.models.Token;
import in.ankit.models.User;
import in.ankit.repositories.RoleRepository;
import in.ankit.repositories.TokenRepository;
import in.ankit.repositories.UserRepository;
import in.ankit.responses.LoginResponse;
import in.ankit.security.JwtTokenUtil;
import in.ankit.utils.MessageKeys;
import in.ankit.utils.RoleType;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends TranslateMessages implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final TokenRepository tokenRepository;
    private final TokenServiceImpl refreshTokenService;
    private final JwtTokenUtil jwtTokenUtil;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User createUser(UserDTO userDTO)
            throws DataIntegrityViolationException, PermissionDenyException {
       
        String phoneNumber = userDTO.getPhoneNumber();
        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new DataIntegrityViolationException(
                    translate(MessageKeys.PHONE_NUMBER_EXISTED));
        }
        Role role = roleRepository.findById(userDTO.getRoleId()).
                orElseThrow(() -> new DataNotFoundException(translate(MessageKeys.ROLE_NOT_FOUND)));
        if (role.getName().equalsIgnoreCase(RoleType.ADMIN)) { 
            throw new BadCredentialsException(
                    translate(MessageKeys.CAN_NOT_CREATE_ACCOUNT_ROLE_ADMIN));
        }

        User newUser = new User();
        BeanUtils.copyProperties(userDTO, newUser);
        newUser.setRole(role);
        newUser.setActive(true); 

        if (userDTO.getFacebookAccountId() == 0 && userDTO.getGoogleAccountId() == 0) {
            String password = userDTO.getPassword();
            String encodedPassword = passwordEncoder.encode(password);
            newUser.setPassword(encodedPassword);
        }

        return userRepository.save(newUser);
    }

    @Override
    public String login(String phoneNumber, String password) throws DataNotFoundException {
        Optional<User> optionalUser = userRepository.findByPhoneNumber(phoneNumber);
        if (optionalUser.isEmpty()) {
            throw new DataNotFoundException(
                    translate(MessageKeys.PHONE_NUMBER_AND_PASSWORD_FAILED)
            );
        }
        User user = optionalUser.get();
        if (user.getFacebookAccountId() == 0 && user.getGoogleAccountId() == 0) {
            if (!passwordEncoder.matches(password, user.getPassword())) {
                throw new BadCredentialsException(
                        translate(MessageKeys.PHONE_NUMBER_AND_PASSWORD_FAILED)
                );
            }
        }
        if (!optionalUser.get().isActive()) {
            throw new DataNotFoundException(translate(MessageKeys.USER_ID_LOCKED));
        }
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        user.getPhoneNumber(),
                        password,
                        user.getAuthorities())
        );
        return jwtTokenUtil.generateToken(user);
    }


    @Override
    public LoginResponse refreshToken(RefreshTokenDTO refreshTokenDTO) {
        Token token = refreshTokenService.verifyRefreshToken(refreshTokenDTO.getRefreshToken());

        //check refreshToken isExpired
        if (token.getExpirationTime().isBefore(Instant.now())) {
            throw new PermissionDenyException(translate(MessageKeys.APP_PERMISSION_DENY_EXCEPTION));
        }

        // generate new token by refreshToken
        return LoginResponse.builder()
                .token(jwtTokenUtil.generateToken(token.getUser()))
                .refreshToken(token.getRefreshToken())
                .build();
    }

    @Override
    public Page<User> findAllUsers(String keyword, Pageable pageable) {
        return userRepository.fillAll(keyword, pageable);
    }

    @Transactional
    @Override
    public void resetPassword(Long userId, String newPassword) throws Exception {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new DataNotFoundException(translate(MessageKeys.USER_NOT_FOUND))
        );
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        userRepository.save(user);

        //reset token
        List<Token> tokens = tokenRepository.findByUser(user);
        tokenRepository.deleteAll(tokens);
    }

    @Transactional
    @Override
    public void blockOrEnable(Long userId, Boolean active) throws DataNotFoundException {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new DataNotFoundException(translate(MessageKeys.USER_NOT_FOUND))
        );
        user.setActive(active);
        userRepository.save(user);
    }

    @Override
    public User getUserDetailsFromToken(String token) throws Exception {
        if (jwtTokenUtil.isTokenExpirated(token)) {
            throw new Exception(translate(MessageKeys.TOKEN_EXPIRATION_TIME));
        }

        String phoneNumber = jwtTokenUtil.extractPhoneNumber(token);
        Optional<User> optionalUser = userRepository.findByPhoneNumber(phoneNumber);

        if (optionalUser.isPresent()) {
            return optionalUser.get();
        } else {
            throw new DataNotFoundException(translate(MessageKeys.USER_NOT_FOUND));
        }
    }

    @Override
    @Transactional
    public User updateUser(Long userId, UpdateUserDTO updateUserDTO)
            throws DataIntegrityViolationException, DataNotFoundException {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new DataNotFoundException(translate(MessageKeys.USER_NOT_FOUND)));

        String phoneNumber = updateUserDTO.getPhoneNumber();
        if (!existingUser.getPhoneNumber().equals(phoneNumber)
                && userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new DataIntegrityViolationException(translate(MessageKeys.PASSWORD_NOT_MATCH));
        }

        if (updateUserDTO.getFullName() != null) {
            existingUser.setFullName(updateUserDTO.getFullName());
        }
        if (updateUserDTO.getPhoneNumber() != null) {
            existingUser.setPhoneNumber(updateUserDTO.getPhoneNumber());
        }
        if (updateUserDTO.getAddress() != null) {
            existingUser.setAddress(updateUserDTO.getAddress());
        }
        if (updateUserDTO.getDateOfBirth() != null) {
            existingUser.setDateOfBirth(updateUserDTO.getDateOfBirth());
        }
        if (updateUserDTO.getFacebookAccountId() > 0) {
            existingUser.setFacebookAccountId(updateUserDTO.getFacebookAccountId());
        }
        if (updateUserDTO.getGoogleAccountId() > 0) {
            existingUser.setGoogleAccountId(updateUserDTO.getGoogleAccountId());
        }

        // update the password
        if (updateUserDTO.getPassword() != null && !updateUserDTO.getPassword().isEmpty()) {
            String newPassword = passwordEncoder.encode(updateUserDTO.getPassword());
            existingUser.setPassword(newPassword);
        }
        return userRepository.save(existingUser);
    }
}
