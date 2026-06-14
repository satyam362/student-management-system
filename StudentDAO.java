import java.sql.*;

public class StudentDAO {

    public void addStudent(Student s) throws SQLException {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO students(name,age,email,course) VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, s.name);
        ps.setInt(2, s.age);
        ps.setString(3, s.email);
        ps.setString(4, s.course);
        ps.executeUpdate();
        System.out.println("Student added!");
        con.close();
    }

    public void viewStudents() throws SQLException {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                rs.getInt("age") + " | " +
                rs.getString("course"));
        }
        con.close();
    }

    public void updateStudent(int id, String newCourse) throws SQLException {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE students SET course=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newCourse);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Student updated!");
        con.close();
    }

    public void deleteStudent(int id) throws SQLException {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Student deleted!");
        con.close();
    }
}