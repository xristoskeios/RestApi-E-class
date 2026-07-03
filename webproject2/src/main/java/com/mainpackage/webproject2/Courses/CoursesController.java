package com.mainpackage.webproject2.Courses;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CoursesController {


    private final CoursesService coursesService;

    public CoursesController(CoursesService coursesService) {
        this.coursesService = coursesService;
    }

    @GetMapping("/all")
    public List<Courses> getAllCourses (){
        return coursesService.getAllCourses();
    }

    @GetMapping("/professors")
    public List<Courses> getCourseAndProfessor(){
        return  coursesService.getCourseAndProfessor();
    }

}
