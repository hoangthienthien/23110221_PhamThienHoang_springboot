package vn.iostar.service;

import vn.iostar.entity.User;
import vn.iostar.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Triển khai các chức năng CRUD + đăng nhập cho User
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Override
    public List<User> findAll() {
        return repo.findAll();
    }

    @Override
    public User save(User entity) {
        return repo.save(entity);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<User> search(String keyword) {
        return repo.findByUsernameContaining(keyword);
    }

    @Override
    public User findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Optional<User> login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password);
    }
}
