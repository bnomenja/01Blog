package blog01.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.data.repository.query.Param;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import blog01.dto.PostDTO;
import blog01.dto.UserProfile;
import blog01.security.UserInfo;
import blog01.service.ProfileService;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final ProfileService profileService;

    public  ProfileController(ProfileService profileService){
        this.profileService = profileService;
    }

    @GetMapping("/{username}")
    public UserProfile getProfile(@PathVariable String username, @AuthenticationPrincipal UserInfo me){
        return profileService.getProfile(username, me.getPseudo());
    }

    @GetMapping("/post/{username}")
    public List<PostDTO> getUserPosts(
        @PathVariable String username,
        @RequestParam(required = false) Instant lastTime, 
        @RequestParam(required = false) Long lastId,
        @AuthenticationPrincipal UserInfo me
    ){
        return profileService.getPosts(username, lastTime, lastId, me.getPseudo());
    }
}
