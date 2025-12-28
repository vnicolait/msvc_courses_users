package org.atorr.springcloud.msvc.users.service;

import org.atorr.springcloud.msvc.users.exceptions.EmailAlreadyExistsException;
import org.atorr.springcloud.msvc.users.exceptions.EntityNotFoundException;
import org.atorr.springcloud.msvc.users.model.entity.User;
import org.atorr.springcloud.msvc.users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository repository;

    @Override
    @Transactional
    public User save(User user) {
        if(repository.existsByEmail(user.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists :"+user.getEmail());
        }
        return repository.save(user);
    }
/* mal devuelves optional y lanzas exception mal o uno o lo otro
    @Override
    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {
       return Optional.of(repository.findById(id).orElseThrow(
               () -> new EntityNotFoundException("User not found"+id)));
    }
*/
    @Override
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("User not found "+id));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        repository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("User not found with id "+id));
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return (List<User>) repository.findAll();
    }

    @Override
    @Transactional
    public User update(User user, Long id) {
       User userDb = repository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("User not found "+id));
       if(repository.existsByEmail(user.getEmail()) &&
               !user.getEmail().equals(userDb.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists :"+user.getEmail());
       }
       userDb.setName(user.getName());
       userDb.setEmail(user.getEmail());
       userDb.setPassword(user.getPassword());

       return repository.save(userDb);
    }
}
