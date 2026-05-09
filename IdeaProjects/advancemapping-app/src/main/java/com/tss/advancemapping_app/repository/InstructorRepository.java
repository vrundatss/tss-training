package com.tss.advancemapping_app.repository;

import com.tss.advancemapping_app.entity.Course;
import com.tss.advancemapping_app.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InstructorRepository extends JpaRepository<Instructor , Long> {

    @Query("SELECT c FROM Course c WHERE c.instructor.instructorId = :instructorId")
    List<Course> findCoursesByInstructorId(Long instructorId);

//    @Query("SELECT i FROM Instructor i WHERE i.name LIKE :prefix")
//    List<Instructor> findInstructorStartsWith(@Param("prefix") String prefix);

    List<Instructor> findByNameStartingWith(String prefix);

    @Query("SELECT COUNT(c) FROM Course c WHERE c.instructor.instructorId = :instructorId")
    Long countCoursesByInstructorId(@Param("instructorId") Long instructorId);
}
