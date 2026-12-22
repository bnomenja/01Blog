package blog01.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import blog01.dto.OtherUserDTO;
import blog01.repository.UserRepository;


@Service
public class UsersService {
    private final UserRepository userRepository;

    public UsersService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<OtherUserDTO> getUsers(Long lastId, Long myID){
        Pageable limit = PageRequest.of(0,10);

        List<OtherUserDTO> users = lastId == null ?
            userRepository.getFirstUsers(myID, limit) :
            userRepository.getUsersAfter(lastId, myID, limit);

        return users;
    }

}
