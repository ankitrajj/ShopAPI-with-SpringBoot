package in.ankit.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.SocialAccount;

public interface SocialAccountRepository extends JpaRepository<SocialAccount, Long> {
}
