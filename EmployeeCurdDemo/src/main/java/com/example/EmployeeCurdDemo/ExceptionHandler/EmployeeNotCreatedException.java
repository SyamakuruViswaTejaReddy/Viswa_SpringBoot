package com.example.EmployeeCurdDemo.ExceptionHandler;

public class EmployeeNotCreatedException extends RuntimeException{
    public EmployeeNotCreatedException(String message) {
        super(message);
    }
}
