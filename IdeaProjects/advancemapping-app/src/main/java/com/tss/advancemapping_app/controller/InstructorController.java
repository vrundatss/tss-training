package com.tss.advancemapping_app.controller;

import com.tss.advancemapping_app.DTO.request.InstructorRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.InstructorResponseDto;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.service.InstructorService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/studentapp")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @PostMapping("/instructors")
    public ResponseEntity<InstructorResponseDto> addNewInstructor(@Valid @RequestBody InstructorRequestDto instructorRequestDto){
        return ResponseEntity.ok(instructorService.createInstructor(instructorRequestDto));
    }

    @PatchMapping("/instructors/courses")
    public ResponseEntity<InstructorResponseDto> assignCourseToInstructor(
            @RequestBody Long instructorId, Long courseId)  throws ResourceNotFoundException {

        return ResponseEntity.ok(
                instructorService.assignCourseToInstructor(courseId, instructorId)
        );
    }

    @GetMapping("/instructors/startsWith")
    public ResponseEntity<List<InstructorResponseDto>> getInstructorsStartsWith(
            @RequestParam String prefix) {

        return ResponseEntity.ok(
                instructorService.getInstructorsStartsWithA(prefix)
        );
    }

    @GetMapping("/instructors/{instructorId}/courses/count")
    public ResponseEntity<String> getCountOfCourses(@PathVariable Long instructorId ) {


        return ResponseEntity.ok(
                instructorService.getCountOfCourses(instructorId)
        );
    }

}
