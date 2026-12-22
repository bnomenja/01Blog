package blog01.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import blog01.entity.Follow;
import blog01.repository.FollowRepository;
import blog01.repository.UserRepository;

@Service
public class FollowService {
    private final FollowRepository followRepository;
    private final UserRepository userRepository;
    
    public FollowService(FollowRepository followRepository, UserRepository userRepository){
        this.followRepository = followRepository;
        this.userRepository = userRepository;
    }
    
    public void follow(Long targetId, Long myId){
        if(targetId.equals(myId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        
        if(!userRepository.existsById(targetId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        
        Follow follow = new Follow();
        
        follow.setFollowed(userRepository.getReferenceById(targetId));
        follow.setFollower(userRepository.getReferenceById(myId));
        
        followRepository.save(follow);
    }
    
    @Transactional
    public void unFollow(Long followedID, Long followerId){
        followRepository.deleteByFollowedIdAndFollowerId(followedID, followerId);;
    }
    
}
