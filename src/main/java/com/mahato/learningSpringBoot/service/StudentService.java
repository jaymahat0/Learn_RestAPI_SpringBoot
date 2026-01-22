package com.mahato.learningSpringBoot.service;

import com.mahato.learningSpringBoot.dto.AddStudentRequestDto;
import com.mahato.learningSpringBoot.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    StudentDto deleteStudentById(Long id);

    StudentDto updateStudentById(AddStudentRequestDto addStudentRequestDto, Long id);

    StudentDto partialUpdateStudent(Long id, Map<String, Object> updates);
}
