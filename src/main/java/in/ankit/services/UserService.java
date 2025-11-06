package in.ankit.services;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import in.ankit.dto.RefreshTokenDTO;
import in.ankit.dto.UpdateUserDTO;
import in.ankit.dto.UserDTO;
import in.ankit.exceptions.DataNotFoundException;
import in.ankit.models.User;
import in.ankit.responses.LoginResponse;

public interface UserService {
    User createUser(UserDTO userDTO) throws Exception;

    String login(String phoneNumber, String password) throws Exception;

    User getUserDetailsFromToken(String token) throws Exception;

    User updateUser(Long userId, UpdateUserDTO updateUserDTO) throws Exception;

    LoginResponse refreshToken(RefreshTokenDTO refreshTokenDTO);

    Page<User> findAllUsers(String keyword, Pageable pageable);

    void resetPassword(Long userId, String newPassword) throws Exception;

    void blockOrEnable(Long userId, Boolean active) throws DataNotFoundException;
}
