package blog01.service;

import java.io.IOException;
import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import blog01.dto.PostCreationRequest;
import blog01.dto.PostDTO;
import blog01.dto.UserDTO;
import blog01.entity.MediaKind;
import blog01.entity.Post;
import blog01.entity.User;
import blog01.repository.PostRepository;
import blog01.repository.UserRepository;
import blog01.security.UserInfo;
import jakarta.transaction.Transactional;

@Service
public class PostService {
    private final FileStorageService fileStorageService;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public PostService(
        FileStorageService fileStorageService,
        UserRepository userRepository,
        PostRepository postRepository
    ){
        this.fileStorageService = fileStorageService;
        this.userRepository = userRepository;
        this.postRepository= postRepository;
    }

    public PostDTO create(PostCreationRequest request, UserInfo user) throws IOException{
        Post post = new Post();
        post.setDescription(request.description());
        
        User owner = userRepository.getReferenceById(user.getId());
        post.setOwner(owner);
        
        MultipartFile file = request.media();
        String fileName = null;

        if(file != null && !file.isEmpty()){
            fileName = fileStorageService.save(file);
            post.setMediaUrl(fileName);
            
            MediaKind kind = file.getContentType().startsWith("video/") ? MediaKind.VIDEO : MediaKind.IMAGE;
            post.setMediaKind(kind);
        }

        try {
            postRepository.save(post);

            return new PostDTO(
                post.getId(),
                UserDTO.from(owner),
                post.getDescription(),
                post.getMediaUrl(),
                post.getMediaKind(),
                post.getCreatedAt(),
                false,
                0L,
                0L
            );
        }catch(RuntimeException e){
            if (fileName != null){
                fileStorageService.delete(fileName);
            }

            throw e;
        }
    }

    @Transactional
    public List<PostDTO> getFeed(
        Instant lastTime,
        Long lastId,
        Long myUserId 
    ){
        Pageable limit = PageRequest.of(0, 10);
        User currentUser = userRepository.getReferenceById(myUserId);

        List<PostDTO> posts = (lastTime == null || lastId == null) ? 
            postRepository.findLatestPosts(currentUser, limit):
            postRepository.findPostsAfter(lastTime, lastId, currentUser, limit);

        return posts;
    }
}
