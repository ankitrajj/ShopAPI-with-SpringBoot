package in.ankit.services;

import in.ankit.models.Token;
import in.ankit.models.User;

public interface TokenService {
    Token addTokenEndRefreshToken(User user, String token, boolean isMobile);
}
