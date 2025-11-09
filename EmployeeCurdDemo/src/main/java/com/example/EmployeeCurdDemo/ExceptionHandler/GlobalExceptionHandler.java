package com.example.EmployeeCurdDemo.ExceptionHandler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Object> handleEmployeeNotFoundException(EmployeeNotFoundException ex){
    logger.error("Employee not found exception: {}", ex.getMessage());
    return new  ResponseEntity<>(new ErrorResponse(new Date(), ex.getMessage(), "Employee Not Found", HttpStatus.NOT_FOUND.value()),HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(EmployeeNotCreatedException.class)
    public ResponseEntity<Object> handleEmployeeNotCreatedException(EmployeeNotCreatedException ex){
    logger.error("Employee not created exception: {}", ex.getMessage());
        return new ResponseEntity<>(new ErrorResponse(new Date(), ex.getMessage(), "Employee Not Created", HttpStatus.BAD_REQUEST.value()), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(EmployeesNotFoundException.class)
    public ResponseEntity<Object> handleEmployeesNotFoundException(EmployeesNotFoundException ex){
    logger.error("Employees not found exception: {}", ex.getMessage());
        return new ResponseEntity<>(new ErrorResponse(new Date(),ex.getMessage(),"Employees Not Found", HttpStatus.NOT_FOUND.value()),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex){
    logger.error("General exception: {}", ex.getMessage());
        return new ResponseEntity<>(new ErrorResponse(new Date(), ex.getMessage(), "Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR.value()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
