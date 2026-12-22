package blog01.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import blog01.dto.OtherUserDTO;
import blog01.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    Optional<User> findByEmail(String email);

    @Query("""
       SELECT new blog01.dto.OtherUserDTO(
        u.id,
        u.username,
        u.avatarUrl,
        u.createdAt,
        EXISTS(
            SELECT 1
            FROM Follow f
            WHERE f.follower.id = :myId
             AND f.followed = u
        )
       )
       FROM User u
       WHERE u.id <> :myId
       ORDER BY u.id ASC
    """)
    List<OtherUserDTO>getFirstUsers(@Param("myId") Long myId, Pageable pageable);
    
    @Query("""
       SELECT new blog01.dto.OtherUserDTO(
        u.id,
        u.username,
        u.avatarUrl,
        u.createdAt,
        EXISTS(
            SELECT 1
            FROM Follow f
            WHERE f.follower.id = :myId
             AND f.followed = u
        )
       )
       FROM User u
       WHERE u.id <> :myId
        AND u.id > :lastId 
       ORDER BY u.id ASC
    """)
    List<OtherUserDTO>getUsersAfter(@Param("lastId") Long lastId, @Param("myId") Long myId, Pageable pageable);
}
