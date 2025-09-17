package vn.iostar.service;

import vn.iostar.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * Service cho các thao tác CRUD + đăng nhập với User
 */
public interface UserService {

    List<User> findAll();

    User save(User entity);

    void delete(Long id);

    List<User> search(String keyword);

    User findById(Long id);

    Optional<User> login(String username, String password);
}
