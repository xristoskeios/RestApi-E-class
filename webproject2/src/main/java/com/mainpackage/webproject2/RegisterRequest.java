package com.mainpackage.webproject2;

public class RegisterRequest {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String department;
    private String email;
    private Integer am; // only used when registering a student

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAm() { return am; }
    public void setAm(Integer am) { this.am = am; }
}
