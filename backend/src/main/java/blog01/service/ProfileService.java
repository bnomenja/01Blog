package blog01.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import blog01.dto.PostDTO;
import blog01.dto.UserProfile;
import blog01.entity.Post;
import blog01.entity.User;
import blog01.repository.PostRepository;
import blog01.repository.UserRepository;

@Service
public class ProfileService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public ProfileService(
        UserRepository userRepository,
        PostRepository postRepository
    ){
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    public UserProfile getProfile(String username, String myUsername){
        User me = userRepository.findByUsername(myUsername).orElseThrow(
           () -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)
        );

        return userRepository.findProfile(username, me.getId()).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );
    }

    public List<PostDTO> getPosts(
        String username,  
        Instant lastTime, 
        Long lastId,
        String myUsername
    ){
        User currentUser = userRepository.findByUsername(myUsername).orElseThrow(
           () -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)
        );

        Pageable limit = PageRequest.of(0, 10);
        
        List<PostDTO> posts = (lastId == null || lastTime == null) ? 
            postRepository.findLatestPostsOf(username, currentUser, limit)  :
            postRepository.findPostsAfterOf(lastTime, lastId, username, currentUser, limit);
        
        return posts;
    }
    
}
