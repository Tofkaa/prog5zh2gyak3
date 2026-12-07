package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

//Ennek kiegészítése, vagy módosítása szükséges lehet, annak függvényében, hogy mi a választott technológia
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/courses")
@Tag(name="Courses", description = "Courses and enrolled students")
public class CourseController {

    private final CourseService courseService;
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    @Operation(operationId = "getCourses", summary = "Lists all active courses")
    public List<CourseDTO> getCourses() {
        return this.courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    @Operation(operationId = "loadCourse", summary = "Loads a course located by a given id")
    public CourseDTO loadCourse(@Parameter(description = "id of the desired course")@PathVariable Long id) {
        return this.courseService.loadCourse(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "createCourse", summary = "create a course")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CourseDTO> createCourse(@Valid @RequestBody SaveCourseDTO dto) {
        CourseDTO course = this.courseService.createCourse(dto);
        URI location = URI.create("/api/courses/" + course.getId());
        return ResponseEntity.created(location).body(course);
    }

    @PutMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "editCourse", summary = "edit a course identified by the given id")
    @ResponseStatus(HttpStatus.OK)
    public CourseDTO editCourse(@Parameter(description = "id of the course to be edited", example = "1")@PathVariable Long id, @Valid @RequestBody SaveCourseDTO dto) {
        return this.courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(operationId = "deleteCourse", summary = "delete a course by id")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@Parameter(description = "id of the course to be deleted") @PathVariable Long id) {
        this.courseService.deleteCourse(id);
    }

    @GetMapping("/{courseId}/students")
    @Operation(operationId = "listEnrolledStudents", summary = "list all students enrolled in a given course identified by id")
    public List<StudentDTO> listEnrolledStudents(@Parameter(description = "id of the course")@PathVariable Long courseId) {
        return this.courseService.listEnrolledStudents(courseId);
    }

    @PutMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "enrollStudent", summary = "enroll a student into a course")
    public void enrollStudent(@Parameter(description = "id of the student")@PathVariable Long studentId, @Parameter(description = "id of the course")@PathVariable Long courseId) {
        this.courseService.enrollStudent(studentId, courseId);
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    @Operation(operationId = "dropStudent", summary = "drop a student from a course")
    public void dropStudent(@Parameter(description = "id of the student")@PathVariable Long studentId, @Parameter(description = "id of the course")@PathVariable Long courseId) {
        this.courseService.dropStudent(studentId, courseId);
    }
}
