package com.example.EmployeeCurdDemo.Service;

import com.example.EmployeeCurdDemo.Entity.Employee;
import com.example.EmployeeCurdDemo.ExceptionHandler.EmployeeNotCreatedException;
import com.example.EmployeeCurdDemo.ExceptionHandler.EmployeeNotFoundException;
import com.example.EmployeeCurdDemo.ExceptionHandler.EmployeesNotFoundException;
import com.example.EmployeeCurdDemo.Repo.EmployeeRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
    private static final Logger logger= LoggerFactory.getLogger(EmployeeService.class);
    public Employee addEmployee(Employee e) {
        if(e.getSalary()<0){
            logger.info("Attempted to create employee with negative salary: {}", e.getSalary());
            throw new EmployeeNotCreatedException("Employee salary cannot be negative");
        }
        logger.info("Creating employee: {}", e);
        return employeeRepo.save(e);
    }

    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        List<Employee>e=employeeRepo.findAll();
        if(e.isEmpty()){
            logger.warn("No employees found in the database");
            throw new EmployeesNotFoundException("No employees found in the database");
        }
        return e;
    }

    public Employee getEmployeeById(int id) {
        return employeeRepo.findById(id).map(employee ->
                                               {logger.info("Employee found with id: {}", id);
                                                return employee;
                                               })
                                        .orElseThrow(()->{
                                                logger.warn("Employee not found with id: {}", id);
                                                 throw new EmployeeNotFoundException("Employee not found with id: " + id);
                                               });
    }

    public void deleteEmployee(int id) {
        if(!employeeRepo.existsById(id)){
            logger.warn("Attempted to delete non-existing employee with id: {}", id);
            throw new EmployeeNotFoundException("Employee not found with id: " + id);
        }
        logger.info("Deleting employee with id: {}", id);
        employeeRepo.deleteById(id);
    }
}
