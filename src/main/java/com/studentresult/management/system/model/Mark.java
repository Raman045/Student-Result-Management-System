package com.studentresult.management.system.model;

public class Mark {
    private Integer id;
    private Integer studentId;
    private Integer subjectId;
    private Integer marksObtained;
    private Integer totalMarks;

    public Mark() {}

    public Mark(Integer id, Integer studentId, Integer subjectId, Integer marksObtained, Integer totalMarks) {
        this.id = id;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.marksObtained = marksObtained;
        this.totalMarks = totalMarks;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }
    public Integer getSubjectId() { return subjectId; }
    public void setSubjectId(Integer subjectId) { this.subjectId = subjectId; }
    public Integer getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Integer marksObtained) { this.marksObtained = marksObtained; }
    public Integer getTotalMarks() { return totalMarks; }
    public void setTotalMarks(Integer totalMarks) { this.totalMarks = totalMarks; }
}
