package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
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
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<StudentDTO> listAllStudents() {
        return this.studentRepository.findAll()
                .stream()
                .map(StudentDTO::from)
                .toList();
    }

    public StudentDTO loadStudent(Long id) {
        return StudentDTO.from(this.getStudentOrThrow(id));
    }

    @Transactional
    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student = new Student(null, dto.getName(), dto.getEmail());
        Student savedStudent = this.studentRepository.save(student);
        return StudentDTO.from(savedStudent);
    }

    @Transactional
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = this.getStudentOrThrow(id);
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        Student savedStudent = this.studentRepository.save(student);
        return StudentDTO.from(savedStudent);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = this.getStudentOrThrow(id);

        for (Course course : courseRepository.findDistinctByStudents_Id(id)) {
            course.getStudents().remove(student);
        }

        courseRepository.flush();

        this.studentRepository.delete(student);
    }

    private Student getStudentOrThrow(Long id) {
        return this.studentRepository.findById(id).orElseThrow(() -> new NotFoundException("nem talalhato diak a megadott id-val: " + id));
    }

}
