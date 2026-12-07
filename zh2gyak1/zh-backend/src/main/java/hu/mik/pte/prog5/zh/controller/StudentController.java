package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name="Students", description = "Students crud")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping
    @Operation(operationId = "listAllStudents", summary = "Lists all students available")
    public List<StudentDTO> listAllStudents() {
        return this.studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(operationId = "loadStudent", summary = "Loads a student by id")
    public StudentDTO loadStudent(@Parameter(description = "id of student") @PathVariable Long id){
        return this.studentService.loadStudent(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "createStudent", summary = "saves a new student")
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody SaveStudentDTO studentDTO) {
        StudentDTO student = this.studentService.createStudent(studentDTO);
        URI location =  URI.create("/api/students/" + student.getId());
        return ResponseEntity.created(location).body(student);
    }

    @PutMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "editStudent", summary = "edit a student's data")
    public StudentDTO editStudent(@Parameter(description = "id of student")@PathVariable Long id, @Valid @RequestBody SaveStudentDTO studentDTO) {
        return this.studentService.updateStudent(id, studentDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(operationId = "deleteStudent", summary = "delete a student by id")
    public void deleteStudent(@Parameter(description = "id of student")@PathVariable Long id) {
        this.studentService.deleteStudent(id);
    }
}
