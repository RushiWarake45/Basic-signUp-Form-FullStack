package com.example.SignUp_Form.controllers;

import com.example.SignUp_Form.entities.Student;
import com.example.SignUp_Form.services.SignUpService;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class SignUpController {
    @Autowired
    SignUpService signUpService;
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return this.signUpService.addBook(student);
    }

    @GetMapping("/students")
    public List<Student> getStudents(){
        return this.signUpService.getAllStudents();
    }

}
