package blog01.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import blog01.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
    @EntityGraph(attributePaths = "owner")
    @Query("SELECT p from Post p ORDER BY p.createdAt DESC, p.id DESC")
    List<Post>findLatestPosts(Pageable pageable);

    @EntityGraph(attributePaths = "owner")
    @Query(""" 
        SELECT p from Post p
        WHERE (p.createdAt < :createdAt)
        OR  (p.createdAt = :createdAt AND p.id < :id)
        ORDER BY p.createdAt DESC, p.id DESC
        """)
    List<Post>findPostsAfter(
        @Param("createdAt") Instant lastTime,
        @Param("id") Long lastId, 
        Pageable pageable
    );

    @EntityGraph(attributePaths = "owner")
    @Query("""
        SELECT p
        FROM Post p
        WHERE p.owner.username = :username
        ORDER BY p.createdAt DESC, p.id DESC  
    """)
    List<Post>findLatestPostsOf(
        @Param("username") String username, 
        Pageable pageable
    );

    
    @EntityGraph(attributePaths = "owner")
    @Query("""
        SELECT p
        FROM Post p
        WHERE (p.owner.username = :username)
            AND ((p.createdAt < :createdAt)
                OR (p.createdAt = :createdAt AND p.id < :lastId) 
            ) 

        ORDER BY p.createdAt DESC, p.id DESC  
    """)
    List<Post>findPostsAfterOf(
        @Param("createdAt") Instant lastTime,
        @Param("lastId") Long lastId,
        @Param("username") String username, 
        Pageable pageable
    );
}
