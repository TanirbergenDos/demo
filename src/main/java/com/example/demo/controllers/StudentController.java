package com.example.demo.controllers;

import com.example.demo.models.dtos.StudentDTO;
import com.example.demo.services.impl.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/student")
public class StudentController {
    private final StudentServiceImpl studentServiceImpl;

    @Autowired
    public StudentController(StudentServiceImpl studentServiceImpl) {
        this.studentServiceImpl = studentServiceImpl;
    }


    @GetMapping
    public List<StudentDTO> hello() {
        return studentServiceImpl.getStudents();
    }

    @PostMapping(path = "/create")
    public void registerNewStudent(@RequestBody StudentDTO student) {
        studentServiceImpl.addNewStudent(student);
    }

    @DeleteMapping(path = "/{studentId}")
    public void deleteStudent(
            @PathVariable("studentId") Long studentId) {
        studentServiceImpl.deleteStudent(studentId);
    }

    @PutMapping(path = "/{studentId}")
    public void updateStudent(
            @PathVariable("studentId") Long studentId,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email) {
        studentServiceImpl.updateStudent(studentId, name, email);
    }
}
