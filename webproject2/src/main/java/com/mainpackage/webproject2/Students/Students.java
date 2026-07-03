package com.mainpackage.webproject2.Students;

import com.mainpackage.webproject2.Grades.Grades;
import com.mainpackage.webproject2.Users.Users;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Students extends Users {

    @Column(name = "am", unique = true, nullable = false)
    private int am;

    @Column(name = "email" , unique = true , nullable = false)
    private String Email;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Grades> gradesList = new ArrayList<>();






    public Students (String UserName , String Name , String Surname , String Department,int am, String password, String Email){
        super(UserName,Name,Surname,password,Department);
        this.am = am;
        this.Email = Email;
        this.setRole("STUDENT");

    }



    public Students() {

    }




    //getter
    public int getAm() {
        return am;
    }

    public String getEmail() {
        return Email;
    }



    //setters

    public void setEmail(String email) {
        Email = email;
    }




}











