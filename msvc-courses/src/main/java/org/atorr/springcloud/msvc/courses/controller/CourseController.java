package org.atorr.springcloud.msvc.courses.controller;

import org.atorr.springcloud.msvc.courses.model.entity.Course;
import org.atorr.springcloud.msvc.courses.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class CourseController {

    @Autowired
    private CourseService service;

    // findAll
    @GetMapping
    public ResponseEntity<List<Course>> findAll(){
        return ResponseEntity.ok(service.finAll());
    }

    // finfById
    @GetMapping("/{id}")
    public ResponseEntity<?> byId(@PathVariable Long id){
        return ResponseEntity.ok(service.findByIdOrThrow(id));
    }

    // update or edit
    @PutMapping("/{id}")
    public ResponseEntity<?> edit(@RequestBody Course course, BindingResult result, @PathVariable Long id){
       if(result.hasErrors()){
           Map<String, String> errors = new HashMap<>();
           result.getFieldErrors().forEach(err ->{
               errors.put(err.getField(), "The field " + err.getField() + "" + err.getDefaultMessage());
           });
           return ResponseEntity.badRequest().body(errors);
       }
        return ResponseEntity.ok(service.edit(course, id));
    }

    //save
    @PostMapping("/")
    public ResponseEntity<?> save(@RequestBody Course course, BindingResult result){
        if(result.hasErrors()){
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(err -> {
                errors.put(err.getField(), "The field " + err.getField() + "" + err.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errors);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(course));
    }
    // delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
