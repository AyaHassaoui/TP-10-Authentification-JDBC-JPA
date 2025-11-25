package ma.fstg.security.spring_security_jpa.Repository;


import ma.fstg.security.spring_security_jpa.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}