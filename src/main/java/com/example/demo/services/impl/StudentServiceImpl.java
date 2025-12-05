package com.example.demo.services.impl;

import com.example.demo.mappers.StudentsMapper;
import com.example.demo.models.dtos.StudentDTO;
import com.example.demo.models.entities.Student;
import com.example.demo.repositories.StudentRepository;
import com.example.demo.services.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentsMapper studentsMapper;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, StudentsMapper studentsMapper) {
        this.studentRepository = studentRepository;
        this.studentsMapper = studentsMapper;
    }

    public List<StudentDTO> getStudents() {

        return studentRepository.findAll()
                .stream()
                .map(studentsMapper::toDTO)
                .toList();
    }

    public void addNewStudent(StudentDTO studentDTO) {
        Optional<Student> studentOptional = studentRepository
                .findStudentByEmail(studentDTO.getEmail());
        if (studentOptional.isPresent()) {
            throw new IllegalStateException("email taken");
        }
        Student student = studentsMapper.toEntity(studentDTO);
        studentRepository.save(student);
    }

    public void deleteStudent(Long studentId) {
        boolean exists = studentRepository.existsById(studentId);
        if (!exists) {
            throw new IllegalStateException("student with id " + studentId + " does not exists");
        }
        studentRepository.deleteById(studentId);
    }

    @Transactional
    public void updateStudent(Long studentId, String name, String email) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalStateException("student with id " + studentId + " does not exists"));
        if (name != null && name.length() > 0 && !Objects.equals(student.getName(), name)) {
            student.setName(name);
        }

        if (email != null && email.length() > 0 && !Objects.equals(student.getEmail(), email)){
            Optional<Student> studentOptional = studentRepository.findStudentByEmail(email);
            if (studentOptional.isPresent()) {
                throw new IllegalStateException("email taken");
            }
            student.setEmail(email);
        }
    }
}
