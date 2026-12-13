package blog01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import blog01.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
