package in.ankit.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.Token;
import in.ankit.models.User;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {

    Token findByToken(String token);

    Optional<Token> findByUserId(Long userId);

    List<Token> findByUser(User user);

    Optional<Token> findByRefreshToken(String refreshToken);
}
