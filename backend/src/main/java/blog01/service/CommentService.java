package blog01.service;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import blog01.dto.CommentDTO;
import blog01.entity.Comment;
import blog01.entity.Post;
import blog01.entity.User;
import blog01.repository.CommentRepository;
import blog01.repository.PostRepository;
import blog01.repository.UserRepository;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentService(
        CommentRepository commentRepository,
        PostRepository postRepository,
        UserRepository userRepository
    ){
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public CommentDTO createComment(Long postId,String content,Long userId){
        User user = userRepository.findById(userId).orElseThrow(
            ()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED)
        );

        Post post = postRepository.findById(postId).orElseThrow(
            ()-> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setPost(post);
        comment.setOwner(user);

        return CommentDTO.from(commentRepository.save(comment));
    }
    
    public List<CommentDTO>getComments(Instant lastTime,Long lastId,Long postId ,Long userId){
        userRepository.findById(userId).orElseThrow(
            ()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED)
        );

        Pageable pageable = PageRequest.of(0,10);

        List<Comment> posts = (lastId == null || lastTime == null ) ? 
        commentRepository.getLatestComments(postId, pageable) :
        commentRepository.getLatestCommentsAfter(lastTime, lastId, postId, pageable);

        return posts.stream().map(CommentDTO::from).toList();
    }

    public long countComments(Long postId) {
        return commentRepository.countByPostId(postId);
    }
}
