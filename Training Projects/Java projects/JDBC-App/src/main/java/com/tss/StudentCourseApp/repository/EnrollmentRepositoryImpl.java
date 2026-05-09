package com.tss.StudentCourseApp.repository;

import com.tss.StudentCourseApp.entity.Enrollment;
import com.tss.config.DBConnection;

import java.sql.*;
import java.util.*;

public class EnrollmentRepositoryImpl implements EnrollmentRepository{
    private Connection connection = DBConnection.connect();

    @Override
    public List<Enrollment> getAllEnrollments() {
        List<Enrollment> enrollments = new ArrayList<>();
        try {
            String query = "select * from enrollment";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                int sid = resultSet.getInt("student_id");
                int cid = resultSet.getInt("course_id");
                double fees_paid = resultSet.getDouble("fees_paid");

                System.out.println("Student ID : " + sid + " | Course ID : " + cid + " | Fees Paid : " +  fees_paid );

                Enrollment enrollment = new Enrollment(
                        resultSet.getInt("student_id"),
                        resultSet.getInt("course_id")
                );
                enrollments.add(enrollment);
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch enrollments : " + e.getMessage());
        }
        return enrollments;
    }

    @Override
    public void assignCourseToStudent(Enrollment enrollment) {
        try {
            List<Enrollment> allEnrollments = getAllEnrollments();

            boolean alreadyEnrolled = allEnrollments.stream()
                    .anyMatch(e -> e.getStudentId() == enrollment.getStudentId()
                            && e.getCourseId() == enrollment.getCourseId());

            if (alreadyEnrolled) {
                System.out.println("\nThis student is already enrolled in this course...Can't enroll again....");
                return;
            }

            String query = "insert into enrollment(student_id, course_id) values (?, ?)";

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1, enrollment.getStudentId());
            preparedStatement.setInt(2, enrollment.getCourseId());

            int rows = preparedStatement.executeUpdate();
            System.out.println(rows + " successful enrollment: Student " + enrollment.getStudentId() + " added to Course " + enrollment.getCourseId());

        } catch (SQLException e) {
            throw new RuntimeException("Failed to assign course : " + e.getMessage());
        }
    }

    @Override
    public void getCoursesByStudentId(int student_id) {
        try {
            String query = "select c.* FROM course c join enrollment e using(course_id) where e.student_id = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setDouble(1,student_id);

            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("===> Courses in Student ID " + student_id );

            while (resultSet.next()) {
                int id = resultSet.getInt("course_id");
                String name = resultSet.getString("course_name");
                double fees= resultSet.getDouble("fees");

                System.out.println("ID : " + id + " | Course Name: " + name + " | Fees: " + fees);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void getStudentsByCourse(int courseId) {
        try {

            String query = "SELECT s.* FROM students s JOIN enrollment e ON s.id = e.student_id WHERE e.course_id = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setDouble(1,courseId);

            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("===> Students in Course ID " + courseId );

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                int rollNumber = resultSet.getInt("roll_number");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                int addressId = resultSet.getInt("address_id");

                System.out.println("ID : " + id + " | Roll No: " + rollNumber + " | Name: " + name + " | Age: " + age + " | Address ID: " + addressId);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void payCourseFee(int studentId, int courseId , double amount) {

        try {
            // for isolation
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            connection.setAutoCommit(false);

            String queryFees = "select fees from course where course_id  = ?";

            PreparedStatement preparedStatementFees = connection.prepareStatement(queryFees);
            preparedStatementFees.setInt(1, courseId);

            ResultSet resultSet = preparedStatementFees.executeQuery();

            String queryFeesPaid = "select fees_paid from enrollment where course_id  = ? AND student_id = ?";
            PreparedStatement preparedStatementFeesPaid = connection.prepareStatement(queryFeesPaid);
            preparedStatementFeesPaid.setInt(1 , courseId);
            preparedStatementFeesPaid.setInt(2 , studentId);

            ResultSet resultSetFeesPaid = preparedStatementFeesPaid.executeQuery();

            double feesPaid=0;
            if(resultSetFeesPaid.next()){
                feesPaid = resultSetFeesPaid.getDouble("fees_paid");
            }

            double totalFees = 0;
            if(resultSet.next()){
                totalFees = resultSet.getDouble("fees");
            }
            else {
                throw new SQLException("Course not found....");
            }

            double pendingFees = totalFees - feesPaid;

            if(amount > pendingFees){
                throw new SQLException("Amount is greater than pending fees...so rollback...");
            }

            String payFeesQuery = "update enrollment set fees_paid  = fees_paid + ? where student_id = ? AND course_id = ?";

            PreparedStatement updateStmt = connection.prepareStatement(payFeesQuery);
            updateStmt.setDouble(1 , amount);
            updateStmt.setInt(2,  studentId);
            updateStmt.setInt(3 ,courseId);

            int row = updateStmt.executeUpdate();
            if(row == 0){
                throw new SQLException("This student is not enrolled in this course....");
            }

            connection.commit();
            System.out.println("Payment of " + amount + " is successful...");

        } catch (SQLException e) {
            try {
                System.out.println("Payment failed...So Rolling back changes : " + e.getMessage());
                connection.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex.getMessage());
            }
        }
        finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }


    }
}
