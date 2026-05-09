package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.StudentRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Instructor;
import com.tss.advancemapping_app.entity.Student;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.mapper.CourseMapper;
import com.tss.advancemapping_app.mapper.StudentMapper;
import com.tss.advancemapping_app.repository.CourseRepository;
import com.tss.advancemapping_app.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;
    private final CourseMapper courseMapper;

    @Override
    public StudentResponseDto addStudent(StudentRequestDto studentRequestDto){

        Student student = studentMapper.toEntity(studentRequestDto);

        Student newStudent = studentRepository.save(student);

        return studentMapper.toResponseDto(newStudent);
        }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return studentMapper
                .toResponseDtoList(studentRepository.findAll());
    }

    @Override
    @Transactional
    public void deleteByRollNo(Long rollNo) {
        Student student = studentRepository.findByRollNo(rollNo);
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Student with rollNo", rollNo)
//                );

        studentRepository.delete(student);
    }

    @Override
    public String assignCourseToStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student", studentId)
                );

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course", courseId)
                );


        if(student.getCourses().contains(course)){
            return "Course assigned successfully to student";
        }

        student.getCourses().add(course);
        studentRepository.save(student);

        return "Course assigned successfully to student";

    }

    @Override
    public List<CourseResponseDto> getCoursesByStudentId(Long studentId) {
        studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No student found for student id : ", studentId));

        List<Course> courses = studentRepository.findCoursesByStudentId(studentId);

        if (studentId == null) {
            throw new ResourceNotFoundException(
                    "No student found for student id : ", studentId
            );
        }

        if (courses.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No courses found for student", studentId
            );
        }

        return courseMapper.toResponseDtoList(courses);
    }

    @Override
    public List<CourseResponseDto> updateCourseAssignment(Long studentId, Long oldCourseId, Long newCourseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student", studentId)
                );

        Course oldCourse = courseRepository.findById(oldCourseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Old Course", oldCourseId)
                );

        Course newCourse = courseRepository.findById(newCourseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("New Course", newCourseId)
                );

        List<Course> courses = student.getCourses();

        if (courses == null || !courses.contains(oldCourse)) {
            throw new ResourceNotFoundException("Old course not assigned to student" , oldCourseId );
        }

        courses.remove(oldCourse);

        if (!courses.contains(newCourse)) {
            courses.add(newCourse);
        }

        studentRepository.save(student);

        return courseMapper.toResponseDtoList(courses);
    }
}
