package com.example.studentcourse.dto;

public class StudentCourseDTO {
    private String studentName;
    private String courseTitle;
    private String courseDescription;

    public StudentCourseDTO(String studentName, String courseTitle, String courseDescription) {
        this.studentName = studentName;
        this.courseTitle = courseTitle;
        this.courseDescription = courseDescription;
    }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }
    public String getCourseDescription() { return courseDescription; }
    public void setCourseDescription(String courseDescription) { this.courseDescription = courseDescription; }
}
