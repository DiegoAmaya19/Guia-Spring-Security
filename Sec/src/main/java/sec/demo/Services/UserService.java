package sec.demo.Services;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import sec.demo.Model.Entity.UserSec;
import sec.demo.Repository.UserRepository;;

@AllArgsConstructor
@Builder
@Service 
public class UserService {

    private final UserRepository userRepository;
       
    public UserSec saveUser(UserSec entity){

        return userRepository.save(entity);
    }

    public UserSec UpdateUser(Long id, UserSec entity){

        var newEntity = userRepository.findById(id).orElseThrow(() -> new NullPointerException());

        newEntity.setUserName(entity.getUserName());

        newEntity.setPassword(entity.getPassword());

        newEntity.setRole(entity.getRole());

        userRepository.save(newEntity);

        return newEntity;        

    }
}
