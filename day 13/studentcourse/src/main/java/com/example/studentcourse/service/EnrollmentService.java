package com.example.studentcourse.service;

import java.time.LocalDate;
import java.util.List;

import com.example.studentcourse.dto.EnrollmentRequestDto;
import com.example.studentcourse.dto.EnrollmentResponseDto;

public interface EnrollmentService {

    EnrollmentResponseDto findById(Long id);
    List<EnrollmentResponseDto> findAll();
    EnrollmentResponseDto save(EnrollmentRequestDto enrollment);
    void deleteById(Long id);
    EnrollmentResponseDto updateEnrollment(Long id, EnrollmentRequestDto enrollment);
    List<EnrollmentResponseDto> findByStudentId(Long studentId);
    List<EnrollmentResponseDto> findByCourseId(Long courseId);
    long countEnrollmentsByCourseId(Long courseId);
    List<EnrollmentResponseDto> getEnrollmentsOnSameDate(LocalDate date);
}
