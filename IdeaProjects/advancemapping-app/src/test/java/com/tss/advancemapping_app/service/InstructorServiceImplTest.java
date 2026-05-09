package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Instructor;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.mapper.CourseMapper;
import com.tss.advancemapping_app.repository.CourseRepository;
import com.tss.advancemapping_app.repository.InstructorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InstructorServiceImplTest {

    @Mock
    private InstructorRepository instructorRepository;

    @Mock
    private CourseMapper courseMapper;

    @Mock
    private CourseResponseDto courseResponseDto;

    @InjectMocks
    private InstructorServiceImpl instructorService;

    private Instructor createInstructor(){
        Instructor instructor = new Instructor();
        instructor.setInstructorId(1L);
        instructor.setName("instructor 1");

        Course course1 = new Course();
        course1.setCourseName("Java");

        Course course2 = new Course();
        course2.setCourseName("AML");

        course1.setInstructor(instructor);
        course2.setInstructor(instructor);

        instructor.setCourses(List.of(course1 , course2));

        return instructor;
    }

    @Test
    void test_getCoursesByInstructorId_success() {

        Instructor instructor = createInstructor();
        List<Course> courses = instructor.getCourses();

        CourseResponseDto dto1  = new CourseResponseDto();
        dto1.setCourseName("Java");

        CourseResponseDto dto2  = new CourseResponseDto();
        dto2.setCourseName("AML");

        when(instructorRepository.findCoursesByInstructorId(instructor.getInstructorId()))
                .thenReturn(courses);

        when(courseMapper.toResponseDto(courses.get(0)))
                .thenReturn(dto1);

        when(courseMapper.toResponseDto(courses.get(1)))
                .thenReturn(dto2);

        List<CourseResponseDto> result =
                instructorService.getCoursesByInstructorId(1L);

        assertEquals(0 , result.size());

        verify(instructorRepository , times(1)).findCoursesByInstructorId(instructor.getInstructorId());
    }

    @Test
    void test_getCoursesByInstructorId_exception() {

        when(instructorRepository.findCoursesByInstructorId(2L))
                .thenReturn(List.of());

        assertThrows(ResourceNotFoundException.class, () -> {
            instructorService.getCoursesByInstructorId(1L);
        });

        verify(instructorRepository, times(1))
                .findCoursesByInstructorId(1L);
    }
}