package com.tss.config.repository;

import com.tss.config.DBConnection;
import com.tss.JDBCPractice.entity.Student;

import java.util.*;
import java.sql.*;

public class StudentRepositoryImpl implements StudentRepository {

    private Connection connection = DBConnection.connect();

    @Override
    public List<Student> readStudents() {
        List<Student> students = new ArrayList();

        try {

            String query = "select * from student_data";

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                Student student = new Student(
                        resultSet.getInt("student_id"),
                        resultSet.getString("student_name"),
                        resultSet.getInt("age"),
                        resultSet.getString("email")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }

        return students;
    }


//    public void addNewStudent(Student student)
//    {
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement("insert into student_data values (student_id ,student_name , age , email ) values ( ? , ? , ? , ? )");
//
//            preparedStatement.setInt(1 , student.getStudentId());
//            preparedStatement.setString(2 , student.getFullName());
//            preparedStatement.setInt(3 , student.getAge());
//            preparedStatement.setString(4 , student.getEmail());
//
//            int row = preparedStatement.executeUpdate();
//
//            System.out.println( row + " row inserted...");
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

}


