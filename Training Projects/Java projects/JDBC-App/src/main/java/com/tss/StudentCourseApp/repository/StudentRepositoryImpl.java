package com.tss.StudentCourseApp.repository;

import com.tss.StudentCourseApp.entity.Address;
import com.tss.config.DBConnection;
import com.tss.StudentCourseApp.entity.Student;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class StudentRepositoryImpl implements StudentRepository {

    private Connection connection = DBConnection.connect();

    @Override
    public List<Student> readStudents() {
        List<Student> students = new ArrayList();

        try {

            String query = "select * from students";

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                int id = resultSet.getInt("id");

                Student student = new Student(
//                        resultSet.getInt("student_id"),
                        resultSet.getInt("roll_number"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getInt("address_id")
                );
                student.setStudentId(id);

                students.add(student);
                System.out.println(student);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }

        return students;
    }

    public void addNewStudent(Student student, Address address) {
        try {
            PreparedStatement preparedStatementAddress = connection.prepareStatement(
                    "INSERT INTO address(city, state, pincode) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatementAddress.setString(1, address.getCity());
            preparedStatementAddress.setString(2, address.getState());
            preparedStatementAddress.setString(3, address.getPincode());

            int addressRows = preparedStatementAddress.executeUpdate();

            ResultSet generatedKeys = preparedStatementAddress.getGeneratedKeys();
            int newAddressId = 0;
            if (generatedKeys.next()) {
                newAddressId = generatedKeys.getInt(1);
            } else {
                throw new SQLException("Failed to insert address, address ID not obtained.");
            }

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO students (roll_number, name, age, address_id) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS

            );

            preparedStatement.setInt(1, student.getRollnumber());
            preparedStatement.setString(2, student.getName());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setInt(4, newAddressId);

            int row = preparedStatement.executeUpdate();

            ResultSet studentKeys = preparedStatement.getGeneratedKeys();
            if (studentKeys.next()) {
                int newStudentId = studentKeys.getInt(1);
                System.out.println("Student inserted with new ID: " + newStudentId);
//                student.setStudentId(newStudentId);
            }
//            System.out.println(row + " student inserted successfully along with their address.");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


//    public void addNewStudent(Student student , Address address)
//    {
//        try {
//            PreparedStatement preparedStatementAddress = connection.prepareStatement("insert into address( city , state , pincode ) values (  ? , ? , ? )");
//
//            preparedStatementAddress.setString(1, address.getCity());
//            preparedStatementAddress.setString(2, address.getState());
//            preparedStatementAddress.setString(3, address.getPincode());
//
//            int addressRows = preparedStatementAddress.executeUpdate();
//
//            ResultSet generatedKeys = preparedStatementAddress.getGeneratedKeys();
//            int newAddressId = 0;
//            if(generatedKeys.next()){
//                newAddressId  = generatedKeys.getInt(1);
//            }else {
//                throw new SQLException("Failed to insert address, address ID not obtained.");
//            }
//
//            PreparedStatement preparedStatement = connection.prepareStatement("insert into students ( roll_number , name , age  , address_id) values (  ? , ? ,? , ? )");
//
////            preparedStatement.setInt(1 , student.getStudentId());
//            preparedStatement.setInt(1 , student.getRollnumber());
//            preparedStatement.setString(2 , student.getName());
//            preparedStatement.setInt(3 , student.getAge());
//            preparedStatement.setInt(4 , newAddressId);
//
//            int row = preparedStatement.executeUpdate();
//
////            System.out.println( row + " row inserted...");
//            System.out.println(row + " student inserted successfully along with their address.");
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

}


