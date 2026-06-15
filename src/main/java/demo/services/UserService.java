package demo.services;

import demo.entity.User;

import java.util.List;
import java.util.Set;

public interface UserService {

    List<User> findAll();
    User findById(Long id);
    void save(String firstName, String lastName, Long age, String email,String password,
              Set<Long> roleIds);
    void update(Long id, String firstName, String lastName, Long age, String email, String password,
                   Set<Long> roleIds);
    void deleteById(Long id);
}
