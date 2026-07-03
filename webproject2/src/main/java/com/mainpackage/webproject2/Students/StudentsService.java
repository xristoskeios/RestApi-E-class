package com.mainpackage.webproject2.Students;

import com.mainpackage.webproject2.Grades.Grades;
import com.mainpackage.webproject2.Grades.GradesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentsService {

    @Autowired
    private GradesRepository gradesRepository;

    public List<Grades> ViewAllGrades(Long id){
       return gradesRepository.findByStudent_Id(id);
    }

    public List<Grades> ViewGradesPerSemester(Long id,int semester){
        return gradesRepository.findByStudent_IdAndCourse_Semester(id,semester);

    }

    public List<Grades> ViewGradesPerCourse ( Long studentId , Long courseId){
        return gradesRepository.findByStudent_IdAndAndCourse_Id(studentId,courseId);
    }

}
