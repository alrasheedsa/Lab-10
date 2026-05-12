package org.example.jobsystem.Service;
import lombok.RequiredArgsConstructor;
import org.example.jobsystem.Model.UserModel;
import org.example.jobsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }


    public void addUser(UserModel userModel) {
        userRepository.save(userModel);
    }

    public Boolean updateUser(Integer id, UserModel userModel) {
        List<UserModel> users = userRepository.findAll();

        for (UserModel u : users) {
            if (u.getId().equals(id)) {
                u.setName(userModel.getName());
                u.setEmail(userModel.getEmail());
                u.setPassword(userModel.getPassword());
                u.setAge(userModel.getAge());
                u.setRole(userModel.getRole());
                userRepository.save(u);
                return true;
            }
        }return false;
    }

    public Boolean deleteUser(Integer id){
        List<UserModel> users = userRepository.findAll();

        for(UserModel u: users){
            if(u.getId().equals(id)){
                userRepository.delete(u);
                return true;
            }
        }return false;
    }
}
