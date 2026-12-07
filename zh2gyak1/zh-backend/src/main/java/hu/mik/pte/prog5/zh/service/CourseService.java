package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;

import java.util.List;

public interface CourseService {

    List<CourseDTO> listAllCourses();

    CourseDTO loadCourse(Long id);

    CourseDTO createCourse(SaveCourseDTO dto);

    CourseDTO updateCourse(Long id, SaveCourseDTO dto);

    void deleteCourse(Long id);

    List<StudentDTO> listEnrolledStudents(Long courseId);

    void enrollStudent(Long studentId, Long courseId);

    void dropStudent(Long studentId, Long courseId);
}