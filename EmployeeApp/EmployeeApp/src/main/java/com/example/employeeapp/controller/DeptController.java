package com.example.employeeapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeeapp.entities.Department;
import com.example.employeeapp.exception.ResourceNotFoundException;
import com.example.employeeapp.repository.DepartmentRepo;

@RestController
public class DeptController {
    @Autowired
    private DepartmentRepo departmentRepo;

    @GetMapping(path = "departments")
    public List<Department> getAll(){
        return departmentRepo.findAll();
    }

    @GetMapping(path = "departments/{id}")
    public Department getById(@PathVariable int id){
        return departmentRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("dept is not found"));
    }

}