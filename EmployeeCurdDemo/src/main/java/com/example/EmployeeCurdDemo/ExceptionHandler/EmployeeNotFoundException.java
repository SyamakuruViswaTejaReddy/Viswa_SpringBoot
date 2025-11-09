package com.example.EmployeeCurdDemo.ExceptionHandler;


public class EmployeeNotFoundException extends  RuntimeException{
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
