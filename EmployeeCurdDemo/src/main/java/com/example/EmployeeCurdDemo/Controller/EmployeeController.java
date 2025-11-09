package com.example.EmployeeCurdDemo.Controller;

import com.example.EmployeeCurdDemo.Entity.Employee;
import com.example.EmployeeCurdDemo.Service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    @Autowired
    private EmployeeService employeeService;
    @PostMapping("/")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee e){
       Employee emp= employeeService.addEmployee(e);
       logger.info("Employee created successfully with id: {}", emp.getEmpId());
       return new ResponseEntity<>(emp, HttpStatus.CREATED);

    }

    @GetMapping("/")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getByEmployeeId(@PathVariable int id){
        Employee emp= employeeService.getEmployeeById(id);
        logger.info("Employee retrieved successfully with id: {}", emp.getEmpId());
        return new ResponseEntity<>(emp,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id,@RequestBody Employee e){
        Employee existingEmp= employeeService.getEmployeeById(id);
        if(existingEmp==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        existingEmp.setEmpName(e.getEmpName());
        existingEmp.setEmpAddress(e.getEmpAddress());
        existingEmp.setEmpEmail(e.getEmpEmail());
        existingEmp.setSalary(e.getSalary());
        Employee updatedEmp= employeeService.addEmployee(existingEmp);
        logger.info("Employee updated successfully with id: {}", updatedEmp.getEmpId());
        return new ResponseEntity<>(updatedEmp,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id){
            employeeService.deleteEmployee(id);
            logger.info("Employee deleted successfully with id: {}", id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
}

