package iuh.angularlearning.service;

import iuh.angularlearning.model.User;
import iuh.angularlearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

public interface UserService {

    public List<User> getAll();

    public User findById(UUID id);

    public void deleteById(UUID id);

    public void insert(User user);

    public void update(User user, UUID id);
}
