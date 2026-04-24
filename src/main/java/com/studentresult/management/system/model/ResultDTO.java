package com.studentresult.management.system.model;

public class ResultDTO {
    private String rollNo;
    private String name;
    private Integer totalMarksObtained;
    private Integer totalPossibleMarks;
    private Double percentage;
    private String grade;
    private Integer rank;

    // Getters and Setters
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getTotalMarksObtained() { return totalMarksObtained; }
    public void setTotalMarksObtained(Integer totalMarksObtained) { this.totalMarksObtained = totalMarksObtained; }
    public Integer getTotalPossibleMarks() { return totalPossibleMarks; }
    public void setTotalPossibleMarks(Integer totalPossibleMarks) { this.totalPossibleMarks = totalPossibleMarks; }
    public Double getPercentage() { return percentage; }
    public void setPercentage(Double percentage) { this.percentage = percentage; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public Integer getRank() { return rank; }
    public void setRank(Integer rank) { this.rank = rank; }
}
