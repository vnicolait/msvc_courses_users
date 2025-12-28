package org.atorr.springcloud.msvc.users.repository;

import org.atorr.springcloud.msvc.users.model.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {

    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);

    @Query("Select u FROM User u WHERE u.email=?1")
    Optional<User> userByEmail(String email);
}
