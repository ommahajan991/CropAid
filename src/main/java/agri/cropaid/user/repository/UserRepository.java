package agri.cropaid.user.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import agri.cropaid.user.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}
