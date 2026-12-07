package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public List<CourseDTO> listAllCourses() {
        return this.courseRepository.findByArchivedFalse().stream()
                .map(CourseDTO::from)
                .toList();
    }

    public CourseDTO loadCourse(Long id) {
        Course course = this.getCourseOrThrow(id);
        return CourseDTO.from(course);
    }

    @Transactional
    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course = new Course(null, dto.getName(), false);

        Course savedCourse = this.courseRepository.save(course);
        return CourseDTO.from(savedCourse);
    }

    @Transactional
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = this.getCourseOrThrow(id);
        course.setName(dto.getName());
        return CourseDTO.from(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = this.getCourseOrThrow(id);
        course.setArchived(true);
    }

    @Override
    public List<StudentDTO> listEnrolledStudents(Long courseId) {
        Course course =  this.getCourseOrThrow(courseId);
        return course.getStudents()
                .stream()
                .map(StudentDTO::from)
                .toList();
    }

    @Transactional
    @Override
    public void enrollStudent(Long studentId, Long courseId) {
        Course course = this.getCourseOrThrow(courseId);
        Student student = this.getStudentOrThrow(studentId);

        course.getStudents().add(student);
    }

    @Transactional
    @Override
    public void dropStudent(Long studentId, Long courseId) {
        Course course = this.getCourseOrThrow(courseId);
        Student student = this.getStudentOrThrow(studentId);

        course.getStudents().remove(student);
    }

    private Course getCourseOrThrow(Long id) {
        return this.courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Nem található kurzus ezzel az azonosítóval: " + id));
    }

    private Student getStudentOrThrow(Long id){
        return this.studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Nem talalhato diak ezzel az azonositoval: " + id));
    }
}
