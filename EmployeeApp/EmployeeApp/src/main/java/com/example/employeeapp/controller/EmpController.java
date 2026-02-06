package com.example.employeeapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeeapp.entities.Employee;
import com.example.employeeapp.repository.DepartmentRepo;
import com.example.employeeapp.repository.EmployeeRepo;

@RestController
public class EmpController {
    @Autowired
    private DepartmentRepo departmentRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @GetMapping(path = "employees")
    public List<Employee> getAllEmp(){
        return employeeRepo.findAll();
    }
}