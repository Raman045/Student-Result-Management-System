package com.studentresult.management.system.controller;

import com.studentresult.management.system.dao.StudentDAO;
import com.studentresult.management.system.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentDAO studentDAO;

    public StudentController(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    @PostMapping
    public void addStudent(@RequestBody Student student) {
        studentDAO.save(student);
    }

    @PutMapping("/{id}")
    public void updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        student.setId(id);
        studentDAO.update(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        studentDAO.delete(id);
    }
}
