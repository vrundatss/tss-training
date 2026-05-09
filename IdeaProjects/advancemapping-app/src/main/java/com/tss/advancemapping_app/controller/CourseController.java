package com.tss.advancemapping_app.controller;

import com.tss.advancemapping_app.DTO.request.CourseRequestDto;
import com.tss.advancemapping_app.DTO.request.InstructorRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.InstructorResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.service.CourseService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/studentapp")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/courses")
    public ResponseEntity<CourseResponseDto> addNewCourse(@Valid @RequestBody CourseRequestDto courseRequestDto){
        return ResponseEntity.ok(courseService.createCourse(courseRequestDto));
    }

    @PatchMapping("/courses/instructors")
    public ResponseEntity<CourseResponseDto> assignInstructorToCourse(
            @RequestBody Long courseId,
            @RequestBody Long instructorId)  throws ResourceNotFoundException {

        return ResponseEntity.ok(
                courseService.assignInstructorToCourse(courseId, instructorId)
        );
    }

    @GetMapping("/courses")
    public ResponseEntity<List<CourseResponseDto>> getAllCourses() {
        List<CourseResponseDto> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/instructors/{instructorId}/courses")
    public ResponseEntity<List<CourseResponseDto>> getCoursesByInstructor(
            @PathVariable Long instructorId) {

        return ResponseEntity.ok(
                courseService.getCoursesByInstructorId(instructorId)
        );
    }

    @GetMapping("/{courseId}/students")
    public ResponseEntity<List<StudentResponseDto>> getStudentsByCourseId(@Valid  @NonNull @PathVariable Long courseId) throws ResourceNotFoundException {
        return ResponseEntity.ok(courseService.getStudentsByCourseId(courseId));
    }

}
