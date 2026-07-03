package com.mainpackage.webproject2.Courses;


import com.mainpackage.webproject2.Courses.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Courses,Long> {


    List<Courses> findCoursesByProfessorsUsernameIsNotNull();
}
