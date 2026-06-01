package service;

import com.example.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import repository.UserRepository;

import java.util.List;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {this.userRepository = userRepository;}

    public void saveUser(User user){
         userRepository.save(user);
    }

    public void deleteUser(int id){
        userRepository.deleteById(id);
    }

    public void updateUser(int id, String name, String lastName, Integer age){
        userRepository.findById(id).ifPresent(user -> {
            user.setName(name);
            user.setLastName(lastName);
            user.setAge(age);
        });
    }

    public void userListOut() {
        System.out.println("Список пользователей:");
        List<User> users = userRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        for (User user : users) {
            System.out.println("id=" + user.getId() +
                    ", name=" + user.getName() +
                    ", lastName=" + user.getLastName() +
                    ", age=" + user.getAge());
        }
        System.out.println("-----------------------");
    }

    public void userWithAddressListOut(){
        System.out.println("Пользователи с адресами:");
        List<User> users = userRepository.findAll();
        for (User user : users){
            System.out.println(user);
        }
        System.out.println("------------------------");
    }

    public void findUsersByHouse(int house) {
        userRepository.findByAddressHouse(house).forEach(System.out::println);
    }

    public void deleteAllUsers(){
        userRepository.deleteAll();
    }
}
