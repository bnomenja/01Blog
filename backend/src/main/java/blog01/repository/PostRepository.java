package blog01.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import blog01.dto.PostDTO;
import blog01.entity.Post;
import blog01.entity.User;

public interface PostRepository extends JpaRepository<Post, Long> {
    String SELECT_POST_DTO = """
        SELECT new blog01.dto.PostDTO(
            p.id,
            new blog01.dto.UserDTO(o.id, o.username, o.role, o.avatarUrl, o.createdAt),
            p.description,
            p.mediaUrl,
            p.mediaKind,
            p.createdAt,
            EXISTS (SELECT 1 FROM Reaction r WHERE r.post = p AND r.reactor = :currentUser),
            (SELECT COUNT(x) FROM Reaction x WHERE x.post = p),
            (SELECT COUNT(c.id) FROM Comment c WHERE c.post = p)
        )
        FROM Post p
        JOIN p.owner o
        """;

    @Query(SELECT_POST_DTO + """
        ORDER BY p.createdAt DESC, p.id DESC
        """)
    List<PostDTO> findLatestPosts(
        @Param("currentUser") User currentUser,
        Pageable pageable
    );

    @Query(SELECT_POST_DTO + """
        WHERE p.createdAt < :createdAt
            OR (p.createdAt = :createdAt AND p.id < :id)
        ORDER BY p.createdAt DESC, p.id DESC
        """)
    List<PostDTO> findPostsAfter(
        @Param("createdAt") Instant lastTime,
        @Param("id") Long lastId,
        @Param("currentUser") User currentUser,
        Pageable pageable
    );

    @Query(SELECT_POST_DTO + """
        WHERE o.username = :username
        ORDER BY p.createdAt DESC, p.id DESC
        """)
    List<PostDTO> findLatestPostsOf(
        @Param("username") String username,
        @Param("currentUser") User currentUser,
        Pageable pageable
    );

    @Query(SELECT_POST_DTO + """
        WHERE o.username = :username
            AND (p.createdAt < :createdAt
                OR (p.createdAt = :createdAt AND p.id < :lastId))
        ORDER BY p.createdAt DESC, p.id DESC
        """)
    List<PostDTO> findPostsAfterOf(
        @Param("createdAt") Instant lastTime,
        @Param("lastId") Long lastId,
        @Param("username") String username,
        @Param("currentUser") User currentUser,
        Pageable pageable
    );
}