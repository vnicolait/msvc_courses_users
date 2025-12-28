package org.atorr.springcloud.msvc.users.service;

import org.atorr.springcloud.msvc.users.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User save(User user);
    //Optional<User> findById(Long id); => service no optional
    User findById(Long id);
    void deleteById(Long id);
    List<User> findAll();

    User update(User user, Long id);
}
