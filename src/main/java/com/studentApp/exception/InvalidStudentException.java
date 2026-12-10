package com.studentApp.exception;

public class InvalidStudentException extends RuntimeException{
    public InvalidStudentException() {
    }
    public InvalidStudentException(String message) {
        super(message);
    }
}
