package com.studentresult.management.system.service;

import com.studentresult.management.system.dao.MarkDAO;
import com.studentresult.management.system.dao.StudentDAO;
import com.studentresult.management.system.model.Mark;
import com.studentresult.management.system.model.ResultDTO;
import com.studentresult.management.system.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResultService {
    private final StudentDAO studentDAO;
    private final MarkDAO markDAO;

    public ResultService(StudentDAO studentDAO, MarkDAO markDAO) {
        this.studentDAO = studentDAO;
        this.markDAO = markDAO;
    }

    public List<ResultDTO> getAllResults() {
        List<Student> students = studentDAO.findAll();
        List<ResultDTO> results = students.stream().map(this::calculateResultForStudent).collect(Collectors.toList());

        // Sort by total marks descending to assign ranks
        results.sort(Comparator.comparing(ResultDTO::getTotalMarksObtained).reversed());

        for (int i = 0; i < results.size(); i++) {
            results.get(i).setRank(i + 1);
        }

        return results;
    }

    public ResultDTO getResultForStudent(Integer studentId) {
        Student student = studentDAO.findById(studentId);
        ResultDTO result = calculateResultForStudent(student);
        
        // Find rank by comparing with all others
        List<ResultDTO> allResults = getAllResults();
        for (ResultDTO r : allResults) {
            if (r.getRollNo().equals(result.getRollNo())) {
                result.setRank(r.getRank());
                break;
            }
        }
        return result;
    }

    private ResultDTO calculateResultForStudent(Student student) {
        List<Mark> marks = markDAO.findByStudentId(student.getId());
        
        int totalObtained = marks.stream().mapToInt(Mark::getMarksObtained).sum();
        int totalPossible = marks.stream().mapToInt(Mark::getTotalMarks).sum();
        
        ResultDTO dto = new ResultDTO();
        dto.setRollNo(student.getRollNo());
        dto.setName(student.getName());
        dto.setTotalMarksObtained(totalObtained);
        dto.setTotalPossibleMarks(totalPossible);
        
        if (totalPossible > 0) {
            double percentage = (double) totalObtained / totalPossible * 100;
            dto.setPercentage(Math.round(percentage * 100.0) / 100.0);
            dto.setGrade(calculateGrade(percentage));
        } else {
            dto.setPercentage(0.0);
            dto.setGrade("N/A");
        }
        
        return dto;
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "F";
    }
}
