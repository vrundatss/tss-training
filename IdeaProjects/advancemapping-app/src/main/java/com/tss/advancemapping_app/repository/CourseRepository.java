package com.tss.advancemapping_app.repository;

import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course , Long> {

    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.courseId = :courseId")
    List<Student> findStudentsByCourseId(Long courseId);
}
