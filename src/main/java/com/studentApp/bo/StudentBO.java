package com.studentApp.bo;

import com.studentApp.dao.StudentDAO;
import com.studentApp.dto.StudentDTO;
import com.studentApp.exception.InvalidStudentException;
import com.studentApp.model.Student;

public class StudentBO {

    private final StudentDAO studentDAO;

    public StudentBO(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    private boolean validateStudent(Student student) {

        if(student == null)
            return false;

        if(student.getName() == null || student.getName().isBlank())
            return false;

        if(student.getEmail() == null || student.getEmail().isBlank())
            return false;

        if(student.getAge() < 1 || student.getAge() > 100)
            return false;

        return true;
    }

    public void insertStudent(Student student) {

        if(!validateStudent(student))
            throw new InvalidStudentException("Invalid student details");

        if(student.getStudentId() != 0)
            throw new InvalidStudentException("Student ID must not be provided");

        studentDAO.saveStudent(student);
    }

    public StudentDTO getStudentById(int id) {

        if(id <= 0)
            throw new InvalidStudentException("Invalid student ID");

        Student student = studentDAO.getStudentById(id);

        if(student == null)
            return null;

        StudentDTO dto = new StudentDTO();

        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());

        return dto;
    }

    public StudentDTO updateStudent(Student student, int id) {

        if(id <= 0 || !validateStudent(student))
            throw new InvalidStudentException("Invalid student details");

        studentDAO.updateStudent(student, id);

        return getStudentById(id);
    }

    public void deleteStudent(int id) {

        if(id <= 0)
            throw new InvalidStudentException("Invalid student ID");

        studentDAO.deleteStudent(id);
    }
}