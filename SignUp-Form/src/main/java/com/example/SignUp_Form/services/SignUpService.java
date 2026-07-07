package com.example.SignUp_Form.services;

import com.example.SignUp_Form.entities.Student;
import com.example.SignUp_Form.repositories.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SignUpService {

    @Autowired
    private StudentRepo studentRepo;

    public Student addBook(Student s){
        return studentRepo.save(s);
    }

    public List<Student> getAllStudents(){
        return this.studentRepo.findAll();
    }


}
