package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.StudentRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface StudentService {
    StudentResponseDto addStudent(StudentRequestDto studentRequestDto);

    List<StudentResponseDto> getAllStudents();

    @Transactional
    void deleteByRollNo(Long rollNo);

    String assignCourseToStudent(Long studentId, Long courseId);

    List<CourseResponseDto> getCoursesByStudentId(Long studentId);

    List<CourseResponseDto> updateCourseAssignment(Long studentId, Long oldCourseId, Long newCourseId);
}
