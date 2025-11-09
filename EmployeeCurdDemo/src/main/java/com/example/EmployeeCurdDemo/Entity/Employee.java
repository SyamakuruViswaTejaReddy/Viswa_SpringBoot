package com.example.EmployeeCurdDemo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="Employee")
public class Employee {
    @Id
    //@SequenceGenerator(name="Employee",sequenceName = "Employee",initialValue = 100,allocationSize = 1)
    //@GeneratedValue(strategy = GenerationType.IDENTITY
    //,generator = "Employee")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private int empId;
    private String empName;
    private String empAddress;
    private String empEmail;
    private double salary;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpAddress() {
        return empAddress;
    }

    public void setEmpAddress(String empAddress) {
        this.empAddress = empAddress;
    }

    public String getEmpEmail() {
        return empEmail;
    }

    public void setEmpEmail(String empEmail) {
        this.empEmail = empEmail;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee(String empName, String empAddress, String empEmail, double salary) {
        this.empName = empName;
        this.empAddress = empAddress;
        this.empEmail = empEmail;
        this.salary = salary;
    }
    public Employee() {
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", empAddress='" + empAddress + '\'' +
                ", empEmail='" + empEmail + '\'' +
                ", salary=" + salary +
                '}';
    }
}
