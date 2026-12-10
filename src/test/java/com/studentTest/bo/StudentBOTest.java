package com.studentTest.bo;

import com.studentApp.bo.StudentBO;
import com.studentApp.dao.StudentDAO;
import com.studentApp.dto.StudentDTO;
import com.studentApp.exception.InvalidStudentException;
import com.studentApp.model.Student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
    class StudentBOTest {

    @Mock
    private StudentDAO studentDAO;

    @InjectMocks
    private StudentBO studentBO;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setStudentId(0);
        student.setName("Rachit");
        student.setEmail("rachit@gmail.com");
        student.setAge(22);
    }

    // 1. Test successful student insertion
    @Test
    void testInsertStudent() {

        assertDoesNotThrow(() -> studentBO.insertStudent(student));

        verify(studentDAO, times(1)).saveStudent(student);
    }

    // 2. Test insertion with invalid student name
    @Test
    void testInsertStudentWithInvalidName() {

        student.setName("");

        assertThrows(
            InvalidStudentException.class,
                () -> studentBO.insertStudent(student)
        );

        verify(studentDAO, never()).saveStudent(any());
    }

    // 3. Test successful retrieval of student
    @Test
    void testGetStudentById() {

        Student expectedStudent = new Student();
        expectedStudent.setStudentId(1);
        expectedStudent.setName("Rachit");
        expectedStudent.setEmail("rachit@gmail.com");
        expectedStudent.setAge(22);

        when(studentDAO.getStudentById(1))
            .thenReturn(expectedStudent);

        StudentDTO result = studentBO.getStudentById(1);

        assertNotNull(result);
        assertEquals("Rachit", result.getName());
        assertEquals("rachit@gmail.com", result.getEmail());
        assertEquals(22, result.getAge());

        verify(studentDAO, times(1)).getStudentById(1);
    }

    // 4. Test retrieval with invalid student ID
    @Test
    void testGetStudentByInvalidId() {

        assertThrows(
                InvalidStudentException.class,
                () -> studentBO.getStudentById(0)
        );

        verify(studentDAO, never()).getStudentById(anyInt());
    }

    // 5. Test successful student update
    @Test
    void testUpdateStudent() {

        student.setStudentId(1);

        Student updatedStudent = new Student();
        updatedStudent.setStudentId(1);
        updatedStudent.setName("Rachit Updated");
        updatedStudent.setEmail("updated@gmail.com");
        updatedStudent.setAge(23);

        when(studentDAO.getStudentById(1))
            .thenReturn(updatedStudent);

        StudentDTO result = studentBO.updateStudent(student, 1);

        assertNotNull(result);
        assertEquals("Rachit Updated", result.getName());

        verify(studentDAO, times(1))
            .updateStudent(student, 1);

        verify(studentDAO, times(1))
            .getStudentById(1);
    }

    // 6. Test update with invalid student details
    @Test
    void testUpdateStudentWithInvalidDetails() {

        student.setStudentId(1);
        student.setAge(150);

        assertThrows(
            InvalidStudentException.class,
                () -> studentBO.updateStudent(student, 1)
        );

        verify(studentDAO, never())
            .updateStudent(any(), anyInt());
    }

    // 7. Test successful student deletion
    @Test
    void testDeleteStudent() {

        assertDoesNotThrow(() -> studentBO.deleteStudent(1));

        verify(studentDAO, times(1)).deleteStudent(1);
    }

    // 8. Test deletion with invalid student ID
    @Test
    void testDeleteStudentWithInvalidId() {

        assertThrows(
                InvalidStudentException.class,
                () -> studentBO.deleteStudent(0)
        );

        verify(studentDAO, never()).deleteStudent(anyInt());
    }
}