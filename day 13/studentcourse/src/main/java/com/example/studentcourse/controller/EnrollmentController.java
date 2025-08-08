package com.example.studentcourse.controller;


import com.example.studentcourse.dto.EnrollmentRequestDto;
import com.example.studentcourse.dto.EnrollmentResponseDto;
import com.example.studentcourse.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController  {

    @Autowired
    private EnrollmentService enrollmentservice;

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDto> getEnrollmentById(@PathVariable Long id) {
        EnrollmentResponseDto enrollment = enrollmentservice.findById(id);
        return ResponseEntity.ok(enrollment);
    }

    @GetMapping
    public List<EnrollmentResponseDto> getAllEnrollments() {
        return enrollmentservice.findAll();
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponseDto> createEnrollment(@RequestBody @Valid EnrollmentRequestDto enrollment) {
        EnrollmentResponseDto saved = enrollmentservice.save(enrollment);
        return ResponseEntity.ok(saved);
    }


    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDto> updateEnrollment(@PathVariable Long id, @RequestBody @Valid EnrollmentRequestDto enrollment) {
        EnrollmentResponseDto updated = enrollmentservice.updateEnrollment(id, enrollment);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        enrollmentservice.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/same-date")
    public List<EnrollmentResponseDto> getEnrollmentsOnSameDate(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return enrollmentservice.getEnrollmentsOnSameDate(date);
    }

    @GetMapping("/student/{studentId}")
    public List<EnrollmentResponseDto> getEnrollmentsByStudentId(@PathVariable Long studentId) {
        return enrollmentservice.findByStudentId(studentId);
    }
    @GetMapping("/course/{courseId}")
    public List<EnrollmentResponseDto> getEnrollmentsByCourseId(@PathVariable Long courseId) {
        return enrollmentservice.findByCourseId(courseId);
    }
    @GetMapping("/count/course/{courseId}")
    public long countEnrollmentsByCourseId(@PathVariable Long courseId) {
        return enrollmentservice.countEnrollmentsByCourseId(courseId);
    }

}
