package org.atorr.springcloud.msvc.courses.repository;

import org.atorr.springcloud.msvc.courses.model.entity.Course;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, Long> {

    boolean existsByName(String name);
}
