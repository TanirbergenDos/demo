package com.example.demo.mappers;

import com.example.demo.models.dtos.StudentDTO;
import com.example.demo.models.entities.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentsMapper {

    public Student toEntity(StudentDTO studentDTO) {
        Student student = new Student();
        student.setEmail(studentDTO.getEmail());
        student.setName(studentDTO.getName());
        student.setDob(studentDTO.getDob());

        return student;
    }

    public StudentDTO toDTO(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setEmail(student.getEmail());
        studentDTO.setName(student.getName());
        studentDTO.setDob(student.getDob());

        return studentDTO;
    }
}
