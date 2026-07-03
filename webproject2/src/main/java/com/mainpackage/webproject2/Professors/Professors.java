package com.mainpackage.webproject2.Professors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mainpackage.webproject2.Courses.Courses;
import com.mainpackage.webproject2.Grades.Grades;
import com.mainpackage.webproject2.Users.Users;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professors")
public class Professors extends Users {

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @OneToMany(mappedBy = "professorsUsername", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Courses> coursesList = new ArrayList<>();

    @OneToMany(mappedBy = "professor",cascade = CascadeType.ALL)
    private List<Grades> gradesList = new ArrayList<>();

    public Professors(String username, String name, String surname,String password, String department, String email) {
        super(username, name, surname, password,department);
        this.email = email;
        this.setRole("PROFESSOR");

    }

    public Professors() {

    }

    //getters
    public String getEmail() {
        return email;
    }


    //setters

    public void setEmail(String email) {
        this.email = email;
    }

}