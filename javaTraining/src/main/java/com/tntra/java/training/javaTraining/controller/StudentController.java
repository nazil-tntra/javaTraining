package com.tntra.java.training.javaTraining.controller;

import com.tntra.java.training.javaTraining.model.Student;
import com.tntra.java.training.javaTraining.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @GetMapping("/id/{myId}")
    public Student getStudentById(@PathVariable Integer myId) {
        return studentRepository.findById(myId).orElse(null);
    }

    @DeleteMapping("/id/{myId}")
    public String deleteStudentById(@PathVariable Integer myId) {
        if(studentRepository.existsById(myId)){
            studentRepository.deleteById(myId);
            return "Deleted!";
        }else{
            return "Record doesn't exist!";
        }
    }

    @PutMapping("/id/{myId}")
    public Student updateStudentById(@PathVariable Integer myId, @RequestBody Student updatedStudent) {
        return studentRepository.findById(myId)
                .map(student -> {
                    student.setName(updatedStudent.getName());
                    student.setDepartment(updatedStudent.getDepartment());
                    return studentRepository.save(student);
                })
                .orElseGet(() -> {
                    updatedStudent.setId(myId);
                    return studentRepository.save(updatedStudent);
                });
    }
}
