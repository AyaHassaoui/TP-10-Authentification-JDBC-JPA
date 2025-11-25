package ma.fstg.security.spring_security_jpa.Repository;

import ma.fstg.security.spring_security_jpa.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

