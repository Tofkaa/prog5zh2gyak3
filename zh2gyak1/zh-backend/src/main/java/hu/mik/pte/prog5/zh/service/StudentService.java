package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;

import java.util.List;

public interface StudentService {

    List<StudentDTO> listAllStudents();

    StudentDTO loadStudent(Long id);

    StudentDTO createStudent(SaveStudentDTO dto);

    StudentDTO updateStudent(Long id, SaveStudentDTO dto);

    void deleteStudent(Long id);
}