package com.example.SignUp_Form.repositories;


import com.example.SignUp_Form.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepo extends JpaRepository<Student,Integer> {

}
