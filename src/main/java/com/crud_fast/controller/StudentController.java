package com.crud_fast.controller;

import com.crud_fast.entity.Student;
import com.crud_fast.service.Studentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/v1/student" )
public class StudentController {
    @Autowired
    Studentservice studentservice;

    @GetMapping
    public List<Student> getAll(){
        return studentservice.getStudent();
    }
    @GetMapping("/{studentId}")
    public Optional<Student> getBId(@PathVariable("studentId") Long studentId ) {
        return studentservice.getStudent(studentId);
    }

    @PostMapping
    public Student saveUpdate(@RequestBody Student student){
        studentservice.saveOrUpdate(student);
        return student;
    }
    @DeleteMapping("/{studentId}")
    public void delete(@PathVariable("studentId") Long studentId){
        studentservice.delete(studentId);
    }
}
