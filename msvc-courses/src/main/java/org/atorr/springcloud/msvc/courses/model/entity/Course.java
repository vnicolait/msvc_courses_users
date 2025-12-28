package org.atorr.springcloud.msvc.courses.model.entity;

import jakarta.persistence.*;
import org.atorr.springcloud.msvc.courses.model.UserDto;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name="course_id") //DUDA poque no pones un Long courseId en Entity CourseUser
    List<CourseUser> courseUsers;
    /*
    Course.id (PK)
    se guarda como FK course_id en la tabla courses_usersCourse.id (PK)
    JPA se encarga de rellenar course_id automáticamente
    ==> “El id del course se guarda como course_id en la tabla courses_users”
    @JoinColumn siempre crea/usa una FK
    “Usa la columna course_id de courses_users para enlazar con Course.id
     */

    @Transient
    List<UserDto> userDtos;

    public Course() {
        this.courseUsers = new ArrayList<>();
        this.userDtos = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CourseUser> getCourseUsers() {
        return courseUsers;
    }

    public void setCourseUsers(List<CourseUser> courseUsers) {
        this.courseUsers = courseUsers;
    }

    public List<UserDto> getUserDtos() {
        return userDtos;
    }

    public void setUserDtos(List<UserDto> userDtos) {
        this.userDtos = userDtos;
    }

    //PORQUE AGREGAR ESTOS METODOS DE AGREGAR COURSE USER AQUI NO SERIA MEJOR EN SERVICE?
    public void addCourseUser(CourseUser courseUser){
        courseUsers.add(courseUser);
    }

    public void removeCourseUser(CourseUser courseUser){
        courseUsers.remove(courseUser);
    }
}
