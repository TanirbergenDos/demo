package com.example.demo.services;

import com.example.demo.models.dtos.StudentDTO;

import java.util.List;

public interface StudentService {

    List<StudentDTO> getStudents();

    void addNewStudent(StudentDTO studentDTO);

    void deleteStudent(Long studentId);

    void updateStudent(Long studentId, String name, String email);


}
