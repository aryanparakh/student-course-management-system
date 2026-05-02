package com.example.studentcourse.repository;

public class StudentCourseView {

    private final String studentName;
    private final String enrollmentNumber;
    private final String courseTitle;
    private final String courseCode;

    public StudentCourseView(String studentName, String enrollmentNumber, String courseTitle, String courseCode) {
        this.studentName = studentName;
        this.enrollmentNumber = enrollmentNumber;
        this.courseTitle = courseTitle;
        this.courseCode = courseCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEnrollmentNumber() {
        return enrollmentNumber;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public String getCourseCode() {
        return courseCode;
    }
}
