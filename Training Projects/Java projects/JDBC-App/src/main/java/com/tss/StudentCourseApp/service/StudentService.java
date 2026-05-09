package com.tss.StudentCourseApp.service;

import com.tss.StudentCourseApp.entity.Address;
import com.tss.StudentCourseApp.entity.Enrollment;
import com.tss.StudentCourseApp.entity.Student;
import com.tss.StudentCourseApp.repository.EnrollmentRepository;
import com.tss.StudentCourseApp.repository.EnrollmentRepositoryImpl;
import com.tss.StudentCourseApp.repository.StudentRepository;
import com.tss.StudentCourseApp.repository.StudentRepositoryImpl;

import java.util.List;

public class StudentService {
    private StudentRepository studentRepo = new StudentRepositoryImpl();
    private EnrollmentRepository enrollmentRepo = new EnrollmentRepositoryImpl();

    public List<Student> getAllStudents(){
            return studentRepo.readStudents();
    }


    public void addNewStudent(Student student , Address address){
        studentRepo.addNewStudent(student , address);
    }


}
