package com.mainpackage.webproject2.Users;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public class Users {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username",unique = true,nullable = false)
    private String username;

    @Column(name = "password" , unique = true,nullable = false, columnDefinition = "CHAR(60)")
    private String  password;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "surname",nullable = false)
    private String surname;

    @Column(name = "role", nullable = false)
    private String role;

    @Column(name = "department" , nullable = false)
    private String department;

    @Column(name = "usersCounter")
    private static int users_counter = 0;

    public Users(String username, String name, String surname,String password, String department)
    {
        this.username = username ;
        this.name = name ;
        this.surname = surname ;
        this.password = password;
        this.department = department ;
        users_counter++;

    }

    public Users(){

    }



    //getters
     public String getUsername (){
        return username;
     }

    public String getName() {
        return name;
    }

    public String getSurName () {
        return surname;
    }

    public String getDepartment () {
        return department;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public static int getUsersCounter() {
        return users_counter;
    }

    public Long getId() {
        return id;
    }

    //setters

    public void setUserName (String username ){
        this.username = username;
    }

    public void setName(String name) {
        this.name = name;
    }

    public  void setSurname (String surname) {
        this.surname = surname;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
