package com.student.Spms.models;

public class StudentResult {

    private String studentName;
    private int totalScore;
    private int averageScore;
    private String weakArea;
    private String overallStatus;

    public StudentResult(String studentName, int totalScore, int averageScore, String weakArea, String overallStatus) {
        this.studentName = studentName;
        this.totalScore = totalScore;
        this.averageScore = averageScore;
        this.weakArea = weakArea;
        this.overallStatus = overallStatus;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getAverageScore() {
        return averageScore;
    }

    public String getWeakArea() {
        return weakArea;
    }

    public String getOverallStatus() {
        return overallStatus;
    }
}
