package blog01.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import blog01.dto.CommentDTO;
import blog01.security.UserInfo;
import blog01.service.CommentService;

@RestController
@RequestMapping("/api/comment")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }

    @PostMapping("/create")
    public CommentDTO createComment(
        @RequestParam Long postId,
        @RequestParam String content,
        @AuthenticationPrincipal UserInfo user
    ){
        return commentService.createComment(postId, content, user.getId());
    }

    @GetMapping
    public List<CommentDTO> getComments(
        @RequestParam(required = false) Instant lastTime,
        @RequestParam(required = false) Long lastId,
        @RequestParam Long postId,
        @AuthenticationPrincipal UserInfo user
    ){
        return commentService.getComments(lastTime, lastId, postId, user.getId());
    }

    @GetMapping("/count")
    public long countComments(@RequestParam Long postId) {
        return commentService.countComments(postId);
    }
}
