package blog01.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import blog01.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("""
        SELECT c FROM Comment c
        JOIN FETCH c.owner
        WHERE c.post.id = :postId
        ORDER BY c.createdAt DESC, c.id DESC
    """)
    List<Comment> getLatestComments(@Param("postId") Long postId, Pageable pageable);

    @Query("""
        SELECT c FROM Comment c
        JOIN FETCH c.owner
        WHERE c.post.id = :postId
          AND (c.createdAt < :createdAt
               OR (c.createdAt = :createdAt AND c.id < :id))
        ORDER BY c.createdAt DESC, c.id DESC
    """)
    List<Comment> getLatestCommentsAfter(
        @Param("createdAt") Instant createdAt,
        @Param("id") Long id,
        @Param("postId") Long postId,
        Pageable pageable
    );

    long countByPostId(Long postId);
}
