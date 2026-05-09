package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.CourseRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Instructor;
import com.tss.advancemapping_app.entity.Student;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.mapper.CourseMapper;
import com.tss.advancemapping_app.mapper.StudentMapper;
import com.tss.advancemapping_app.repository.CourseRepository;
import com.tss.advancemapping_app.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService{

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final StudentMapper studentMapper;
    private final InstructorRepository instructorRepository;

    @Override
    public CourseResponseDto createCourse(CourseRequestDto courseRequestDto){

        Course course =courseMapper.toEntity(courseRequestDto);

        return courseMapper.toResponseDto(courseRepository.save(course));
    }

    @Override
    public CourseResponseDto assignInstructorToCourse(Long courseId, Long instructorId) throws ResourceNotFoundException{

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course", courseId)
                );

        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor", instructorId)
                );

        course.setInstructor(instructor);

        return courseMapper.toResponseDto(courseRepository.save(course));
    }

    @Override
    @Transactional
    public List<CourseResponseDto> getAllCourses() {
        return courseMapper.toResponseDtoList(courseRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponseDto> getCoursesByInstructorId(Long instructorId) {

        instructorRepository.findById(instructorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No instructor found for instructor id : ", instructorId));

        List<Course> courses = instructorRepository.findCoursesByInstructorId(instructorId);

        if (instructorId == null) {
            throw new ResourceNotFoundException(
                    "No courses found for instructor id : ", instructorId
            );
        }

        if (courses.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No courses found for instructor", instructorId
            );
        }

        return courseMapper.toResponseDtoList(courses);
    }

    @Override
    public List<StudentResponseDto> getStudentsByCourseId(Long courseId) {
        courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No course found for course id : ", courseId));

        List<Student> students = courseRepository.findStudentsByCourseId(courseId);

        if (courseId == null) {
            throw new ResourceNotFoundException(
                    "No course found for course id : ", courseId
            );
        }

        if (students.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No Students found for course id ", courseId
            );
        }

        return studentMapper.toResponseDtoList(students);
    }
}
