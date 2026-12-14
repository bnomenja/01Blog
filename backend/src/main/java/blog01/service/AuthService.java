package blog01.service;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import blog01.dto.RegisterRequest;
import blog01.dto.UserDTO;
import blog01.entity.User;
import blog01.repository.UserRepository;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final FileStorageService fileStorageService;


    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, FileStorageService fileStorageService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.fileStorageService = fileStorageService;
    }

    public void register(RegisterRequest request) throws IOException{
        String email = request.email();
        String userName = request.username();

        if (userRepository.existsByUsername(userName) || userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "username or email already exists");
        }
        
        User user = new User();
        user.setEmail(email);
        user.setUsername(userName);
        user.setPassword(passwordEncoder.encode(request.password()));
        
        String fileName = null;
        MultipartFile avatar = request.avatar();

        if (avatar != null && !avatar.isEmpty()){
            fileName = fileStorageService.save(avatar);
            user.setAvatarUrl(fileName);
        }

        try{
            userRepository.save(user);
            return;
        }catch(RuntimeException e){
            if (fileName != null) {
                fileStorageService.delete(fileName);
            }

            throw e;
        }
    }

    public UserDTO getById(Long id){
        User user = userRepository.findById(id).orElseThrow(
            ()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "user not found")
        );

        return UserDTO.from(user);
    }
}
