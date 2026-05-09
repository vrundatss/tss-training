package com.tss.StudentCourseApp.repository;

import com.tss.StudentCourseApp.entity.Course;
import com.tss.StudentCourseApp.entity.Student;
import com.tss.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryImpl implements CourseRepository{

    private Connection connection = DBConnection.connect();

    @Override
    public List<Course> readCourses() {
        List<Course> courses = new ArrayList();

        try {

            String query = "select * from course";

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(query);


            while (resultSet.next()) {
                int id = resultSet.getInt("course_id");

                Course course = new Course(
                        resultSet.getString("course_name"),
                        resultSet.getDouble("fees")
                );
                course.setCourseId(id);
                System.out.println(course);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }

        return courses;
    }

    @Override
    public void addNewCourse(Course course) {
        try {

            PreparedStatement preparedStatement = connection.prepareStatement("insert into course (course_name , fees ) values ( ? , ? )");

            preparedStatement.setString(1, course.getCourseName());
            preparedStatement.setDouble(2, course.getFees());

            int row = preparedStatement.executeUpdate();
            System.out.println(row + " course inserted successfully...");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

}
