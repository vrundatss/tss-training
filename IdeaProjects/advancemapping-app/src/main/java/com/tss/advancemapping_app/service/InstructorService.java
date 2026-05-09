package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.InstructorRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.InstructorResponseDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface InstructorService{

    InstructorResponseDto createInstructor(InstructorRequestDto instructorRequestDto);

    InstructorResponseDto assignCourseToInstructor(Long courseId, Long instructorId);

    List<InstructorResponseDto> getInstructorsStartsWithA(String s);

    String getCountOfCourses(Long instructorId);

    @Transactional(readOnly = true)
    List<CourseResponseDto> getCoursesByInstructorId(Long instructorId);
}
