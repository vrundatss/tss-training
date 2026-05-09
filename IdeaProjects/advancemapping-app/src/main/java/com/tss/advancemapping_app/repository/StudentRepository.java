package com.tss.advancemapping_app.repository;

import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Student;
import org.apache.el.stream.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student ,Long> {

    Student findByRollNo(Long rollNo);

    @Query("SELECT c FROM Course c JOIN c.students s WHERE s.studentId = :studentId")
    List<Course> findCoursesByStudentId(@Param("studentId") Long studentId);
}
