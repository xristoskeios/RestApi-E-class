package com.mainpackage.webproject2.Professors;


import com.mainpackage.webproject2.Courses.Courses;
import com.mainpackage.webproject2.Grades.Grades;
import com.mainpackage.webproject2.Grades.GradesRepository;
import com.mainpackage.webproject2.Professors.Professors;
import com.mainpackage.webproject2.Courses.CourseRepository;
import com.mainpackage.webproject2.Professors.ProfessorsRepository;
import com.mainpackage.webproject2.Students.Students;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorsService {

    @Autowired
    private final ProfessorsRepository professorsRepository;

    @Autowired
    private GradesRepository gradesRepository;

    @Autowired
    private final CourseRepository courseRepository;

    public ProfessorsService(ProfessorsRepository professorsRepository, CourseRepository courseRepository) {
        this.professorsRepository = professorsRepository;
        this.courseRepository = courseRepository;
    }


    @Transactional
    public Courses addCourseToProfessor(String username, Courses course ) {
        Professors professor = professorsRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Professor with username: " + username + " not found"));

        course.setProfessors(professor);

        return courseRepository.save(course);
    }

    public List<Grades> ViewAllGrades(){
        return gradesRepository.findAll();
    }

    public void AddCourseGrade(Students student, Courses course , Professors professor, int gradeValue){

        Grades grade = new Grades(student,course,professor,gradeValue);
        gradesRepository.save(grade);

    }

}
