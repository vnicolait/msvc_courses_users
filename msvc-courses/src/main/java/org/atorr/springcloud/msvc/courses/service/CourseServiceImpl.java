package org.atorr.springcloud.msvc.courses.service;

import feign.FeignException;
import org.atorr.springcloud.msvc.courses.client.UserFeignClient;
import org.atorr.springcloud.msvc.courses.model.UserDto;
import org.atorr.springcloud.msvc.courses.model.entity.Course;
import org.atorr.springcloud.msvc.courses.exception.EntityNotFoundException;
import org.atorr.springcloud.msvc.courses.exception.NameAlreadyExistException;
import org.atorr.springcloud.msvc.courses.model.entity.CourseUser;
import org.atorr.springcloud.msvc.courses.repository.CourseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);
    @Autowired
    private CourseRepository repository;

    @Autowired
    UserFeignClient client;

    @Override
    public List<Course> finAll() {
        return (List<Course>) repository.findAll();
    }

    @Override
    public Course findByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Course not found with that id :" + id));
    }

    @Override
    public Course save(Course course) {
       if(repository.existsByName(course.getName())){
            throw new NameAlreadyExistException("Course name already exist "+course.getName());
        }
        return repository.save(course);
    }

    @Override
    public void deleteById(Long id) {
        repository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Course not found " + id));
        repository.deleteById(id);
    }

    @Override
    public Course edit(Course course, Long id) {
     Course courseDb = findByIdOrThrow(id);
     courseDb.setName(course.getName());
     return repository.save(courseDb);
    }

    @Override
    public Optional<UserDto> assignUser(UserDto userDto, Long courseId) {
        Course course = findByIdOrThrow(courseId);
        try {
            UserDto userMsvc = client.detail(userDto.getId());
          // missing implementation
                CourseUser courseUser = new CourseUser();
            courseUser.setUserId(userMsvc.getId());
            course.addCourseUser(courseUser);
            repository.save(course);
            return Optional.of(userMsvc);
        }catch(FeignException ex){
            log.info("Error calling users service {}:", ex.status());
            return Optional.empty();
        }
    }

    @Override
    public Optional<UserDto> createUser(UserDto userDto, Long courseId) {
        Course course = findByIdOrThrow(courseId);

        UserDto userNewMsvc = client.create(userDto);
        CourseUser courseUser = new CourseUser();
        courseUser.setUserId(userNewMsvc.getId());
        course.addCourseUser(courseUser);
        repository.save(course);

        return Optional.of(userNewMsvc);
    }

    @Override
    public Optional<UserDto> removeUserFromCourse(UserDto userDto, Long courseId) {
        Course course = findByIdOrThrow(courseId);

        UserDto userMsvc = client.detail(userDto.getId());
        CourseUser courseUser = new CourseUser();
        // courseUser.setUserId(userMsvc.getId()); PREGUNTAR SI SE LE DEBE ASIGNAR USUARIO QUE DEBE ELIMINARSE
        course.removeCourseUser(courseUser);
        repository.save(course);
        return Optional.of(userMsvc);
    }
}