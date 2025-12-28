package org.atorr.springcloud.msvc.courses.service;

import org.atorr.springcloud.msvc.courses.model.UserDto;
import org.atorr.springcloud.msvc.courses.model.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> finAll();
    Course findByIdOrThrow(Long id);
    Course save(Course course);
    void deleteById(Long id);
    Course edit(Course course, Long id);

    // methods remote
    Optional<UserDto> assignUser(UserDto userDto, Long courseId);
    Optional<UserDto> createUser(UserDto userDto, Long courseId);
    Optional<UserDto> removeUserFromCourse(UserDto userDto, Long courseId);
}
