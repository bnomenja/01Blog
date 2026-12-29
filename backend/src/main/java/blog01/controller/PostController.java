package blog01.controller;

import java.io.IOException;
import java.time.Instant;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import blog01.dto.PostCreationRequest;
import blog01.dto.PostDTO;
import blog01.dto.PostUpdateRequest;
import blog01.security.UserInfo;
import blog01.service.PostService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/post")
public class PostController {
    private final PostService postService;

    public  PostController(PostService postService){
        this.postService = postService;
    }

    @PutMapping(value = "/{postId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PostDTO updatePost(
        @PathVariable Long postId,
        @Valid @ModelAttribute PostUpdateRequest request,
        @AuthenticationPrincipal UserInfo user
    ) throws IOException{
        return postService.update(postId, request, user);
    }

    @DeleteMapping("/{postId}")
    public void deletePost(
        @PathVariable Long postId,
        @AuthenticationPrincipal UserInfo user
    ){
        postService.removePost(postId, user);
    }

    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PostDTO createPost(
        @Valid @ModelAttribute PostCreationRequest request,
        @AuthenticationPrincipal UserInfo user
    ) throws IOException{
        return postService.create(request, user);
    }

    @GetMapping
    public List<PostDTO> getFeed(
        @RequestParam(required = false) Instant lastTime,
        @RequestParam(required = false) Long lastId,
        @AuthenticationPrincipal UserInfo me
    ){
        return this.postService.getFeed(lastTime, lastId, me.getId());
    }
}
