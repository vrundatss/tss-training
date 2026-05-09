package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.CourseRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CourseService {
    CourseResponseDto createCourse(CourseRequestDto courseRequestDto);

    CourseResponseDto assignInstructorToCourse(Long courseId, Long instructorId);

    List<CourseResponseDto> getAllCourses();

    @Transactional(readOnly = true)
    List<CourseResponseDto> getCoursesByInstructorId(Long instructorId);

    List<StudentResponseDto> getStudentsByCourseId(Long courseId);
}
