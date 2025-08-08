package com.example.studentcourse.dto;

import java.time.LocalDate;

public class EnrollmentResponseDto {

    private Long id;
    private LocalDate enrollmentdate;
    private String studentName;
    private String courseName;
    private Long studentid;
    private Long courseid;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public LocalDate getEnrollmentdate() {
        return enrollmentdate;
    }
    public void setEnrollmentdate(LocalDate enrollmentdate) {
        this.enrollmentdate = enrollmentdate;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public Long getStudentid() {
        return studentid;
    }
    public void setStudentid(Long studentid) {
        this.studentid = studentid;
    }
    public Long getCourseid() {
        return courseid;
    }
    public void setCourseid(Long courseid) {
        this.courseid = courseid;
    }

 
    
}
