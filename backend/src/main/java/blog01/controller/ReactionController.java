package blog01.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RestController;

import blog01.security.UserInfo;
import blog01.service.ReactionService;

@RestController
@RequestMapping("/api/reaction")
public class ReactionController {
    private final ReactionService reactionService;

    public ReactionController(ReactionService reactionService){
        this.reactionService = reactionService;
    }


    @PostMapping("/posts/{postId}")
    public void addReactionOnPost(
        @PathVariable Long postId, 
        @AuthenticationPrincipal UserInfo user
    ){
        reactionService.addPostReaction(postId, user.getId());
    }

    @DeleteMapping("/posts/{postId}")
    public void deleteReactionOnPost(
        @PathVariable Long postId, 
        @AuthenticationPrincipal UserInfo user
    ){
        reactionService.removePostReaction(postId, user.getId());
    }

}
