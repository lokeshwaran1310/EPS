package com.example.studentcourse.mapper;

import com.example.studentcourse.domain.Enrollment;
import com.example.studentcourse.domain.Student;
import com.example.studentcourse.domain.Course;
import com.example.studentcourse.dto.EnrollmentRequestDto;
import com.example.studentcourse.dto.EnrollmentResponseDto;

public class EnrollmentMapper {

    public static Enrollment toEnrollment(EnrollmentRequestDto enrollmentRequestDto, Student student, Course course) {
        if (enrollmentRequestDto == null || student == null || course == null) {
            throw new IllegalArgumentException("Enrollment request, student, and course must not be null");
        }
        Enrollment enroll = new Enrollment();
        enroll.setEnrollmentdate(enrollmentRequestDto.getEnrollmentdate());
        enroll.setStudent(student);
        enroll.setCourse(course);
        return enroll;
    }

    public static EnrollmentResponseDto toEnrollmentResponseDto(Enrollment enroll) {
        if (enroll == null) {
            throw new IllegalArgumentException("Enrollment must not be null");
        }
        EnrollmentResponseDto dto = new EnrollmentResponseDto();
        dto.setId(enroll.getId());
        dto.setEnrollmentdate(enroll.getEnrollmentdate());
        dto.setStudentid(enroll.getStudent().getId());
        dto.setStudentName(enroll.getStudent().getName());
        dto.setCourseid(enroll.getCourse().getId());
        dto.setCourseName(enroll.getCourse().getTitle());

        return dto;
    }
}
