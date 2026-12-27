package blog01.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import blog01.entity.Post;
import blog01.entity.Reaction;
import blog01.entity.User;
import blog01.repository.PostRepository;
import blog01.repository.ReactionRepository;
import blog01.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class ReactionService {
    private final ReactionRepository reactionRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public ReactionService (
        ReactionRepository reactionRepository,
        UserRepository userRepository,
        PostRepository postRepository
    ){
        this.reactionRepository = reactionRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    public void addPostReaction(Long postID, Long userID){
        User user = userRepository.getReferenceById(userID);

        Post post = postRepository.findById(postID).orElseThrow(
            ()-> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        Reaction reaction = new Reaction(); 
        reaction.setPost(post);
        reaction.setReactor(user);

        reactionRepository.save(reaction);
    }

    @Transactional
    public void removePostReaction(Long postID, Long userID){
        reactionRepository.deleteByPostIdAndReactorId(postID, userID);
    }
}
