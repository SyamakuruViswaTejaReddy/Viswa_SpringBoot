package com.example.EmployeeCurdDemo.ExceptionHandler;

public class EmployeesNotFoundException extends RuntimeException{
    public EmployeesNotFoundException(String message) {
        super(message);
    }
}
