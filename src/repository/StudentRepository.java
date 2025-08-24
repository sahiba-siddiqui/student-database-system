
package repository;
import Model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    private Connection con;

    // Constructor accepts a Connection object
    public StudentRepository(Connection con) {
        this.con = con;
    }

    // Add a new student to the database
    public void addStudent(Student student) throws SQLException {
        String query = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, student.getId());
        ps.setString(2, student.getName());
        ps.setInt(3, student.getAge());
        ps.executeUpdate();
    }

    // Get a student by their ID
    public Student getStudentById(int id) throws SQLException {
        String query = "SELECT * FROM students WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age")
            );
        }
        return null;
    }

    // Get all students in the database
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            students.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age")
            ));
        }
        return students;
    }
}
