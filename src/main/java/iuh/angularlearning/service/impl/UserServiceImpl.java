package iuh.angularlearning.service.impl;

import iuh.angularlearning.model.User;
import iuh.angularlearning.repository.UserRepository;
import iuh.angularlearning.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(UUID id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }

    @Override
    public void insert(User user) {
        userRepository.save(user);
    }


    @Override
    public void update(User user, UUID id) {
        User user1 = userRepository.findById(id).orElse(null);
        if(user1 != null) {
            user1.setName(user.getName()); 
            user1.setAge(user.getAge());   
            userRepository.save(user1);    
        }
    }
}
