package com.tss.advancemapping_app.repository;

import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Instructor;
import org.apache.el.stream.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class InstructorRepositoryTest {

    @Autowired
    private InstructorRepository instructorRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Test
    void findCoursesByInstructorId(){

        Instructor instructor = new Instructor();
        instructor.setName("instructor 1");

        Instructor savedInstructor = instructorRepository.save(instructor);

        Course course1 = new Course();
        course1.setCourseName("XYZ");
        course1.setInstructor(savedInstructor);

        Course course2 = new Course();
        course2.setCourseName("AML");
        course2.setInstructor(savedInstructor);

        courseRepository.saveAll(List.of(course1, course2));

        List<Course> result =
                instructorRepository.findCoursesByInstructorId(savedInstructor.getInstructorId());

        assertEquals(2, result.size());

        assertEquals("XYZ" , result.get(0).getCourseName());
        assertEquals("AML" , result.get(1).getCourseName());

    }
}