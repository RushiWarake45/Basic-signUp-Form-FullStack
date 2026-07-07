package com.example.SignUp_Form.entities;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    private int id;

    private String name;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", mark=" + mark +
                ", gender=" + gender +
                '}';
    }

    private int mark;

    public Student(int id, String name, int mark, Gender gender) {
        this.id = id;
        this.name = name;
        this.mark = mark;
        this.gender = gender;
    }

    @Enumerated(EnumType.STRING)
    private Gender gender;


    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }


    public Student() {
    }
}
