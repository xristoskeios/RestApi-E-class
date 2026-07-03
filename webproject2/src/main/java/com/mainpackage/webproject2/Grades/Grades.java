package com.mainpackage.webproject2.Grades;

import com.mainpackage.webproject2.Courses.Courses;
import com.mainpackage.webproject2.Professors.Professors;
import com.mainpackage.webproject2.Students.Students;
import jakarta.persistence.*;

@Entity
@Table(name = "grades")
public class Grades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;


    private int gradeValue;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Students student ;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Courses course;

    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professors professor;


    public Grades(Students student,Courses course,Professors professor,int gradeValue){
        this.student = student;
        this.course = course;
        this.professor = professor;
        this.gradeValue = gradeValue;

    }


    //getters


    public Courses getCourse() {
        return course;
    }

    public Students getStudent() {
        return student;
    }

    public Integer getGradeValue() {
        return gradeValue;
    }

    public Professors getProfessor() {
        return professor;
    }

    //setters


    public void setGradeValue(Integer gradeValue) {
        this.gradeValue = gradeValue;
    }

    public void setCourse(Courses course) {
        this.course = course;
    }

    public void setStudent(Students student) {
        this.student = student;
    }

    public void setProfessor(Professors professor) {
        this.professor = professor;
    }
}
