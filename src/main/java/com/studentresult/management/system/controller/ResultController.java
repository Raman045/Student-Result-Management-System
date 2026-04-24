package com.studentresult.management.system.controller;

import com.studentresult.management.system.dao.MarkDAO;
import com.studentresult.management.system.model.Mark;
import com.studentresult.management.system.model.ResultDTO;
import com.studentresult.management.system.service.ResultService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class ResultController {
    private final ResultService resultService;
    private final MarkDAO markDAO;

    public ResultController(ResultService resultService, MarkDAO markDAO) {
        this.resultService = resultService;
        this.markDAO = markDAO;
    }

    @GetMapping
    public List<ResultDTO> getAllResults() {
        return resultService.getAllResults();
    }

    @GetMapping("/{studentId}")
    public ResultDTO getStudentResult(@PathVariable Integer studentId) {
        return resultService.getResultForStudent(studentId);
    }

    @PostMapping("/marks")
    public void saveMarks(@RequestBody List<Mark> marks) {
        for (Mark mark : marks) {
            markDAO.upsert(mark);
        }
    }
    
    @GetMapping("/student/{studentId}/marks")
    public List<Mark> getMarksByStudent(@PathVariable Integer studentId) {
        return markDAO.findByStudentId(studentId);
    }
}
