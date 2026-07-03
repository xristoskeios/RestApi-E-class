package com.mainpackage.webproject2.Courses;

import com.mainpackage.webproject2.Courses.Courses;
import com.mainpackage.webproject2.Courses.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesService  {

    private final CourseRepository courseRepository ;

    public CoursesService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }



    public List<Courses> getAllCourses(){
        return courseRepository.findAll();
    }

    public List<Courses> getCourseAndProfessor () {
        return courseRepository.findCoursesByProfessorsUsernameIsNotNull();
    }
}
