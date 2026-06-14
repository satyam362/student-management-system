import java.sql.*;

public class DatabaseConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db",
            "root",
            "Satyam@123"
        );
    }
}