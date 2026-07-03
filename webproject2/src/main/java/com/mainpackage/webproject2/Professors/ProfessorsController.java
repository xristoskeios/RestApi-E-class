package com.mainpackage.webproject2.Professors;


import com.mainpackage.webproject2.Courses.Courses;
import com.mainpackage.webproject2.Courses.CoursesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/professor")
public class ProfessorsController {


    private final ProfessorsService professorsService;


    public ProfessorsController(ProfessorsService professorsService, CoursesService coursesService) {
        this.professorsService = professorsService;
    }

  @PostMapping("/{username}/courses")
        public ResponseEntity<Courses> addCourse(@PathVariable String username , @RequestBody Courses course){
            Courses savedCourse = professorsService.addCourseToProfessor(username,course);
            return ResponseEntity.ok(savedCourse);
        }

}
