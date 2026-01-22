package com.mahato.learningSpringBoot.controller;

import com.mahato.learningSpringBoot.dto.AddStudentRequestDto;
import com.mahato.learningSpringBoot.dto.StudentDto;
import com.mahato.learningSpringBoot.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return new ResponseEntity<>(studentService.getStudentById(id),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<StudentDto> uploadStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
        return new ResponseEntity<>(studentService.createNewStudent(addStudentRequestDto),HttpStatus.CREATED);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<StudentDto> deleteStudent(@PathVariable Long id) {
        return new ResponseEntity<>(studentService.deleteStudentById(id), HttpStatus.OK);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<StudentDto> updateStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto, @PathVariable Long id) {
        return new ResponseEntity<>(studentService.updateStudentById(addStudentRequestDto,id),HttpStatus.ACCEPTED);
    }

    @PatchMapping("partialUpdate/{id}")
    public ResponseEntity<StudentDto> partialUpdateStudent(@PathVariable Long id,@RequestBody Map<String,Object> updates) {
        return new ResponseEntity<>(studentService.partialUpdateStudent(id,updates),HttpStatus.ACCEPTED);
    }
}
