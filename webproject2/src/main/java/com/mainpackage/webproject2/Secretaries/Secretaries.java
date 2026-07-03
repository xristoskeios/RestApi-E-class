package com.mainpackage.webproject2.Secretaries;

import com.mainpackage.webproject2.Users.Users;
import jakarta.persistence.*;

@Entity
@Table(name = "secretaries")
public class Secretaries extends Users {


    @Column(name = "email" , unique = true , nullable = false)
    private String email;



    public Secretaries(String UserName, String Name, String Surname,String password, String Department, String email) {
        super(UserName, Name, Surname,password, Department);
        this.email = email;
        this.setRole("SECRETARY");

    }

    public Secretaries() {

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