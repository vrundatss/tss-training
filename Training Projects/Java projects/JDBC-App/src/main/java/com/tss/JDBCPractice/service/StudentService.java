package com.tss.JDBCPractice.service;

import com.tss.JDBCPractice.entity.Student;
import com.tss.config.repository.StudentRepository;
import com.tss.config.repository.StudentRepositoryImpl;
import java.util.*;

public class StudentService {
    private StudentRepository studentRepo = new StudentRepositoryImpl();

    public List<Student> getAllStudents(){
            return studentRepo.readStudents();
    }
//
//    public void addNewStudent(Student student){
//        studentRepo.addNewStudent(student);
//    }

}
