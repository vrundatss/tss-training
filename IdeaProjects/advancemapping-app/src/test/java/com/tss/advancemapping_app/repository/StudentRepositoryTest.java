package com.tss.advancemapping_app.repository;

import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private StudentRepository studentRepository;

    @Test
    void findCoursesByStudentId(){
        Course course1 = new Course();
        course1.setCourseName("Java");
        Course course2 = new Course();
        course2.setCourseName("Spring Boot");

        courseRepository.saveAll(List.of(course1, course2));

        Student student1 = new Student();
        student1.setName("Vrunda");
        student1.setRollNo(1L);
        student1.setCourses(List.of(course1));

        Student student2 = new Student();
        student2.setName("XYZ");
        student2.setRollNo(2L);
        student2.setCourses(List.of(course1 , course2));

        studentRepository.saveAll(List.of(student1 , student2));

        List<Course>  courses =  studentRepository.findCoursesByStudentId(student1.getStudentId());

        assertEquals(1 , courses.size());

        List<Course>  result =  studentRepository.findCoursesByStudentId(student2.getStudentId());

        assertEquals(2 , result.size());


    }
}