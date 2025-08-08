package com.example.studentcourse.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class EnrollmentRequestDto {

    @NotNull(message = "Enrollment date cannot be null")
    private LocalDate enrollmentDate;

    @NotNull(message = "Student ID cannot be null")
    @Positive(message = "Student ID must be positive")
    private Long studentId;

    @NotNull(message = "Course ID cannot be null")
    @Positive(message = "Course ID must be positive")
    private Long courseId;

    public LocalDate getEnrollmentdate() {
        return enrollmentDate;
    }

    public void setEnrollmentdate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}
