package blog01.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import blog01.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long>{
    Notification findByReceiverId(Long receiverId);
    long countByReceiverIdAndReadFalse(Long receiverId);
    Optional<Notification> findByIdAndReceiverId(Long id, Long receiverId);

    @EntityGraph(attributePaths = {"post", "post.owner"})
    List<Notification> findByReceiverIdOrderByCreatedAtDescIdDesc(Long receiverId, Pageable pageable);

    @EntityGraph(attributePaths = {"post", "post.owner"})
    @Query("""
        SELECT n FROM Notification n
        WHERE n.receiver.id = :receiverId
          AND (n.createdAt < :lastTime
               OR (n.createdAt = :lastTime AND n.id < :lastId))
        ORDER BY n.createdAt DESC, n.id DESC
    """)
    List<Notification> findAfter(
        @Param("receiverId") Long receiverId,
        @Param("lastTime") Instant lastTime,
        @Param("lastId") Long lastId,
        Pageable pageable
    );

    @EntityGraph(attributePaths = {"post", "post.owner"})
    @Query("""
        SELECT n FROM Notification n
        WHERE n.receiver.id = :receiverId
          AND (n.createdAt > :firstTime
               OR (n.createdAt = :firstTime AND n.id > :firstId))
        ORDER BY n.createdAt ASC, n.id ASC
    """)
    List<Notification> findNewer(
        @Param("receiverId") Long receiverId,
        @Param("firstTime") Instant firstTime,
        @Param("firstId") Long firstId,
        Pageable pageable
    );

    @Modifying
    @Query("""
        INSERT INTO Notification(post, receiver, read, createdAt)
        SELECT p, f.follower, false, instant
        FROM Follow f 
        JOIN Post p ON p.owner = f.followed
        WHERE p.id = :postId
    """)
    int notifyFollowers(@Param("postId") Long postId);
}
