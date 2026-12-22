package blog01.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import blog01.dto.OtherUserDTO;
import blog01.security.UserInfo;
import blog01.service.FollowService;
import blog01.service.UsersService;

@RestController
@RequestMapping("/api/users")
public class FollowController {
    private final UsersService usersService;
    private final FollowService followService;

    public FollowController(UsersService usersService, FollowService followService){
        this.usersService = usersService;
        this.followService = followService;
    }

    @GetMapping
    public List<OtherUserDTO> getUsers(
        @RequestParam(required = false) Long lastId,
        @AuthenticationPrincipal UserInfo user
    ){
        return usersService.getUsers(lastId, user.getId());
    }

    @PostMapping(value = "/{id}/follow")
    public void followUser(@PathVariable Long id, @AuthenticationPrincipal UserInfo user){
        this.followService.follow(id, user.getId());
    }

    @DeleteMapping(value = "/{id}/follow")
    public void unfollowUser(@PathVariable Long id, @AuthenticationPrincipal UserInfo user){
        this.followService.unFollow(id, user.getId());
    }
}
