package blog01.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import blog01.entity.User;
import blog01.repository.UserRepository;
import blog01.security.UserInfo;

@Service
public class UserInfoService implements UserDetailsService {
    private final UserRepository userRepository;
    
    public UserInfoService(UserRepository repo){
        this.userRepository = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user =  userRepository.findByEmail(email).orElseThrow(
            () -> new UsernameNotFoundException("invalid credentials")
        );

        return new UserInfo(user);
    }

}
