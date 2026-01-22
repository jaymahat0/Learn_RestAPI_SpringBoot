package com.mahato.learningSpringBoot.service.implementation;

import com.mahato.learningSpringBoot.dto.AddStudentRequestDto;
import com.mahato.learningSpringBoot.dto.StudentDto;
import com.mahato.learningSpringBoot.entity.Student;
import com.mahato.learningSpringBoot.repository.StudentRepository;
import com.mahato.learningSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor    //Constructor with all the final variable will be created.
public class StudentServiceImplementation implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student->new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student Not Found"));
        return new StudentDto(student.getId(),student.getName(),student.getEmail());
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = new Student();
        newStudent.setName(addStudentRequestDto.getName());
        newStudent.setEmail(addStudentRequestDto.getEmail());

        Student student = studentRepository.save(newStudent);

        return new StudentDto(student.getId(),student.getName(),student.getEmail());
    }

    @Override
    public StudentDto deleteStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student Not Found"));
        studentRepository.deleteById(id);
        return new StudentDto(student.getId(),student.getName(),student.getEmail());
    }

    @Override
    public StudentDto updateStudentById(AddStudentRequestDto addStudentRequestDto, Long id) {
        Student student = null;
        try {
            student = studentRepository.getReferenceById(id);
            student.setName(addStudentRequestDto.getName());
            student.setEmail(addStudentRequestDto.getEmail());
            studentRepository.save(student);
        } catch(Exception e) {
            log.error("e: ", e);
        }
        assert student != null;
        return new StudentDto(student.getId(),student.getName(),student.getEmail());
    }

    @Override
    public StudentDto partialUpdateStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student with id " + id + " not found."));

        updates.forEach((field,value)-> {
                switch (field) {
                    case "name":
                        student.setName((String) value);
                        break;
                    case "email":
                        student.setEmail((String) value);
                        break;
                    default:
                        throw new IllegalArgumentException("Field " + field + " not found.");
                }
                });

        Student savedStudent = studentRepository.save(student);

        return new StudentDto(savedStudent.getId(),savedStudent.getName(),savedStudent.getEmail());
    }
}
