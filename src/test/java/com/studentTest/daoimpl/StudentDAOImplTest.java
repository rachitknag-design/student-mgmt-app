package com.studentTest.daoimpl;

import com.studentApp.config.DBConnection;
import com.studentApp.daoimpl.StudentDAOImpl;
import com.studentApp.model.Student;

import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class StudentDAOImplTest {

    private Connection connection;
    private StudentDAOImpl studentDAO;

    private Student student;

    @BeforeEach
    void setUp() throws SQLException {

        connection = DBConnection.getConnection();

        assertNotNull(connection, "Database connection failed");

        studentDAO = new StudentDAOImpl(connection);

        student = new Student();
        student.setName("Test Student");
        student.setEmail("test_" + System.nanoTime() + "@gmail.com");
        student.setAge(22);
    }

    @AfterEach
    void tearDown() throws SQLException {

        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    // 1. Test inserting a student
    @Test
    void testSaveStudent() throws SQLException {

        studentDAO.saveStudent(student);

        String query = "SELECT * FROM student WHERE email = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setString(1, student.getEmail());

            try (ResultSet rs = pstmt.executeQuery()) {

                assertTrue(rs.next());

                assertEquals(student.getName(), rs.getString("name"));
                assertEquals(student.getEmail(), rs.getString("email"));
                assertEquals(student.getAge(), rs.getInt("age"));
            }
        }
    }

    // 2. Test retrieving a student
    @Test
    void testGetStudentById() throws SQLException {

        studentDAO.saveStudent(student);

        int studentId = getStudentIdByEmail(student.getEmail());

        Student result = studentDAO.getStudentById(studentId);

        assertNotNull(result);
        assertEquals(student.getName(), result.getName());
        assertEquals(student.getEmail(), result.getEmail());
        assertEquals(student.getAge(), result.getAge());
    }

    // 3. Test updating a student
    @Test
    void testUpdateStudent() throws SQLException {

        studentDAO.saveStudent(student);

        int studentId = getStudentIdByEmail(student.getEmail());

        student.setName("Updated Student");
        student.setEmail("updated_" + System.nanoTime() + "@gmail.com");
        student.setAge(23);

        studentDAO.updateStudent(student, studentId);

        Student result = studentDAO.getStudentById(studentId);

        assertNotNull(result);
        assertEquals("Updated Student", result.getName());
        assertEquals(23, result.getAge());
    }

    // 4. Test deleting a student
    @Test
    void testDeleteStudent() throws SQLException {

        studentDAO.saveStudent(student);

        int studentId = getStudentIdByEmail(student.getEmail());

        studentDAO.deleteStudent(studentId);

        Student result = studentDAO.getStudentById(studentId);

        assertNull(result);
    }

    // Helper method to retrieve generated ID
    private int getStudentIdByEmail(String email) throws SQLException {

        String query = "SELECT student_id FROM student WHERE email = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("student_id");
                }
            }
        }

        throw new SQLException("Student not found");
    }
}
