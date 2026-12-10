package com.studentApp.dao;

import com.studentApp.model.Student;

public interface StudentDAO {

    void saveStudent(Student student);

    Student getStudentById(int id);

    void updateStudent(Student student, int id);

    void deleteStudent(int id);
}