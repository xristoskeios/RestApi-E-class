package com.mainpackage.webproject2.Grades;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradesRepository extends JpaRepository<Grades,Long> {


    List<Grades> findByStudent_Id(Long id);
    List<Grades> findByStudent_IdAndCourse_Semester(Long id , int semester);

    List<Grades> findByStudent_IdAndAndCourse_Id(Long id , Long course_id);
}
