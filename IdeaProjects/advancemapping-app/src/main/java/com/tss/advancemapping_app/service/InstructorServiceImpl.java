package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.InstructorRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.DTO.response.InstructorResponseDto;
import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Instructor;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.mapper.CourseMapper;
import com.tss.advancemapping_app.mapper.InstructorMapper;
import com.tss.advancemapping_app.repository.CourseRepository;
import com.tss.advancemapping_app.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService{

    private final InstructorRepository instructorRepository;
    private final InstructorMapper instructorMapper;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public InstructorResponseDto createInstructor(InstructorRequestDto instructorRequestDto){

        Instructor instructor =instructorMapper.toEntity(instructorRequestDto);

        return instructorMapper.toResponseDto(instructorRepository.save(instructor));
    }

    @Override
    public InstructorResponseDto assignCourseToInstructor(Long instructorId, Long courseId) {
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor", instructorId)
                );

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course", courseId)
                );

        course.setInstructor(instructor);
        courseRepository.save(course);
        return instructorMapper.toResponseDto(instructor);
    }

    @Override
    public List<InstructorResponseDto> getInstructorsStartsWithA(String s) {
//        List<Instructor> instructors  = instructorRepository.findInstructorStartsWith(s);

        List<Instructor> instructors  = instructorRepository.findByNameStartingWith(s);
//        List<Instructor> findByNameStartingWithIgnoreCase(String prefix);
        return instructorMapper.toResponseDtoList(instructors);
    }

    @Override
    public String getCountOfCourses(Long instructorId) {
        Long count = instructorRepository.countCoursesByInstructorId(instructorId);

        if (count == 0) {
            throw new ResourceNotFoundException( "No courses found for instructor with id: " , instructorId);
        }

        return "Total courses for instructor " + instructorId + " : " + count;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponseDto> getCoursesByInstructorId(Long instructorId) {

//        instructorRepository.findById(instructorId)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException(
//                                "No instructor found for instructor id : ", instructorId));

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
}
