package com.tss.advancemapping_app.controller;

import com.tss.advancemapping_app.DTO.request.StudentRequestDto;
import com.tss.advancemapping_app.DTO.response.AddressResponseDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.InstructorResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.entity.Student;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.service.AddressService;
import com.tss.advancemapping_app.service.StudentService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/studentapp")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final AddressService addressService;

    @PostMapping("/students/add")
    public ResponseEntity<StudentResponseDto> addNewStudent(@Valid @RequestBody StudentRequestDto studentRequestDto){
        return ResponseEntity.ok(studentService.addStudent(studentRequestDto));
    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{rollNo}/address")
    public ResponseEntity<AddressResponseDto> fetchAddressByStudentRollNo(@Valid  @NonNull @PathVariable Long rollNo) throws ResourceNotFoundException {
        return ResponseEntity.ok(addressService.addressByStudentRollNo(rollNo));
    }

    @DeleteMapping("/students/rollNo/{rollNo}")
    public ResponseEntity<String> deleteByRollNo(@PathVariable Long rollNo) {

        studentService.deleteByRollNo(rollNo);

        return ResponseEntity.ok("Student deleted successfully with rollNo: " + rollNo);
    }

    @PatchMapping("/students/{studentId}/courses/{courseId}")
    public ResponseEntity<String> assignCourseToStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return ResponseEntity.ok(
                studentService.assignCourseToStudent(studentId, courseId)
        );
    }

    @GetMapping("/{studentId}/courses")
    public ResponseEntity<List<CourseResponseDto>> getCoursesByStudentId(@Valid  @NonNull @PathVariable Long studentId) throws ResourceNotFoundException {
        return ResponseEntity.ok(studentService.getCoursesByStudentId(studentId));
    }

    @PatchMapping("/students/{studentId}/courses")
    public ResponseEntity<List<CourseResponseDto>> updateCourseAssignment(
            @PathVariable Long studentId,
            @RequestParam Long oldCourseId,
            @RequestParam Long newCourseId) {

        return ResponseEntity.ok(
                studentService.updateCourseAssignment(studentId, oldCourseId, newCourseId)
        );
    }
}
