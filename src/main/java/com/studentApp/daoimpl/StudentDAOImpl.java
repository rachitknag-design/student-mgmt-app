package com.studentApp.daoimpl;

import com.studentApp.dao.StudentDAO;
import com.studentApp.model.Student;

import java.sql.*;

public class StudentDAOImpl implements StudentDAO {

    private final Connection conn;

    public StudentDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void saveStudent(Student student) {

        String query = "INSERT INTO student(name, email, age) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setInt(3, student.getAge());

            pstmt.executeUpdate();

            System.out.println("Student registered successfully.");

        } catch (SQLException e) {
            throw new RuntimeException("Student registration failed.", e);
        }
    }

    @Override
    public Student getStudentById(int id) {

        String query = "SELECT * FROM student WHERE student_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    Student student = new Student();

                    student.setStudentId(rs.getInt("student_id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    student.setAge(rs.getInt("age"));

                    return student;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving student.", e);
        }
    }

    @Override
    public void updateStudent(Student student, int id) {

        String query = "UPDATE student SET name = ?, email = ?, age = ? WHERE student_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setInt(3, student.getAge());
            pstmt.setInt(4, id);

            int rows = pstmt.executeUpdate();

            if (rows == 0) {
                System.out.println("Student not found.");
            } else {
                System.out.println("Student updated successfully.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Student update failed.", e);
        }
    }

    @Override
    public void deleteStudent(int id) {

        String query = "DELETE FROM student WHERE student_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows == 0) {
                System.out.println("Student not found.");
            } else {
                System.out.println("Student deleted successfully.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Student deletion failed.", e);
        }
    }
}