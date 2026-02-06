package com.example.employeeapp.service;

import com.example.employeeapp.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse getEmployeeById(Integer id);
}
