import com.tss.config.DBConnection;
import com.tss.JDBCPractice.controller.StudentController;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Connection connection = DBConnection.connect();

        StudentController studentController = new StudentController();

        studentController.realAllStudents();
        studentController.addNewStudent();
    }
}
