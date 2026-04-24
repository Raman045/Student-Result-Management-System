package com.studentresult.management.system.controller;

import com.studentresult.management.system.dao.SubjectDAO;
import com.studentresult.management.system.model.Subject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {
    private final SubjectDAO subjectDAO;

    public SubjectController(SubjectDAO subjectDAO) {
        this.subjectDAO = subjectDAO;
    }

    @GetMapping
    public List<Subject> getAllSubjects() {
        return subjectDAO.findAll();
    }
}
