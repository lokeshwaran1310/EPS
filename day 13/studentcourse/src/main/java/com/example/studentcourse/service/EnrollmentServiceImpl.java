package com.example.studentcourse.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentcourse.domain.Course;
import com.example.studentcourse.domain.Enrollment;
import com.example.studentcourse.domain.Student;
import com.example.studentcourse.dto.EnrollmentRequestDto;
import com.example.studentcourse.dto.EnrollmentResponseDto;
import com.example.studentcourse.exceptions.DuplicateResourceException;
import com.example.studentcourse.exceptions.InvalidRequestException;
import com.example.studentcourse.exceptions.ResourceNotFoundException;
import com.example.studentcourse.mapper.EnrollmentMapper;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.EnrollmentRepository;
import com.example.studentcourse.repository.StudentRepository;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;

    @Override
    public EnrollmentResponseDto findById(Long id) {
        if(id == null || id <= 0){
            throw new InvalidRequestException("Enrollment ID must be a positive number");
        }
        Enrollment enrollment = enrollmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Enrollment with ID " + id + " not found"));
        return EnrollmentMapper.toEnrollmentResponseDto(enrollment);
    }

    @Override
    public List<EnrollmentResponseDto> findAll() {
        List <Enrollment> enrolls =enrollmentRepository.findAll();
        if(enrolls.isEmpty()){
            throw new ResourceNotFoundException("No enrollments found");
        }
        return enrolls.stream().map(EnrollmentMapper::toEnrollmentResponseDto).collect(Collectors.toList());
    }

    @Override
    public EnrollmentResponseDto save(EnrollmentRequestDto enrollmentRequest) {
        Long studentId = enrollmentRequest.getStudentId();
        Long courseId = enrollmentRequest.getCourseId();
        
        Student student = studentRepository.findById(studentId)
            .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + studentId + " not found"));
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new ResourceNotFoundException("Course with ID " + courseId + " not found"));
        
        if(enrollmentRequest.getEnrollmentdate().isBefore(java.time.LocalDate.of(2000, 1, 1))) {
            throw new InvalidRequestException("Enrollment date cannot be before 2000-01-01");
        }
        if(enrollmentRequest.getEnrollmentdate().isAfter(java.time.LocalDate.now())) {
            throw new InvalidRequestException("Enrollment date cannot be in the future");
        }
            
        Enrollment enrollment = EnrollmentMapper.toEnrollment(enrollmentRequest, student, course);
        Enrollment saved = enrollmentRepository.save(enrollment);
        return EnrollmentMapper.toEnrollmentResponseDto(saved);
    }

    @Override
    public void deleteById(Long id) {
        if(id == null || id <= 0){
            throw new InvalidRequestException("Enrollment ID must be a positive number");
        }
        if(!enrollmentRepository.existsById(id)){
            throw new ResourceNotFoundException("Enrollment with ID " + id + " not found");
        }
        enrollmentRepository.deleteById(id);
    }

    @Override
    public EnrollmentResponseDto updateEnrollment(Long id, EnrollmentRequestDto enrollmentRequest) {
        if(id == null || id <= 0){
            throw new InvalidRequestException("Enrollment ID must be a positive number");
        }
        
        Enrollment existing = enrollmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Enrollment with ID " + id + " not found"));
            
        existing.setEnrollmentdate(enrollmentRequest.getEnrollmentdate());
        
        Enrollment updated = enrollmentRepository.save(existing);
        return EnrollmentMapper.toEnrollmentResponseDto(updated);
    }

    @Override
    public List<EnrollmentResponseDto> findByStudentId(Long studentId) {
        if(studentId == null || studentId <= 0){
            throw new InvalidRequestException("Student ID must be a positive number");
        }
        List<Enrollment> enrolls = enrollmentRepository.findByStudentId(studentId);
        if(enrolls.isEmpty()){
            throw new ResourceNotFoundException("No enrollments found for student ID " + studentId);
        }
        return enrolls.stream().map(EnrollmentMapper::toEnrollmentResponseDto).collect(Collectors.toList());
    }

    @Override
    public List<EnrollmentResponseDto> findByCourseId(Long courseId) {
        if(courseId == null || courseId <= 0){
            throw new InvalidRequestException("Course ID must be a positive number");
        }
        List<Enrollment> enrolls = enrollmentRepository.findByCourseId(courseId);
        if(enrolls.isEmpty()){
            throw new ResourceNotFoundException("No enrollments found for course ID " + courseId);
        }
        return enrolls.stream().map(EnrollmentMapper::toEnrollmentResponseDto).collect(Collectors.toList());
    }

    @Override
    public long countEnrollmentsByCourseId(Long courseId){
        if(courseId == null || courseId <= 0){
            throw new InvalidRequestException("Course ID must be a positive number");
        }
        return enrollmentRepository.countEnrollmentsByCourseId(courseId);
    }
    @Override
    public List<EnrollmentResponseDto> getEnrollmentsOnSameDate(LocalDate date) {
        if(date == null){
            throw new InvalidRequestException("Date cannot be null");
        }
        List<Enrollment> enrollments = enrollmentRepository.getEnrollmentsOnSameDate(date);
        if(enrollments.isEmpty()){
            throw new ResourceNotFoundException("No enrollments found for date " + date);
        }
        return enrollments.stream().map(EnrollmentMapper::toEnrollmentResponseDto).collect(Collectors.toList());
    }
}
