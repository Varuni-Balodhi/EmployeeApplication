package com.example.employeeapp.service;

import com.example.employeeapp.dto.response.DepartmentResponse;

import java.util.List;

public interface DepartmentService {

    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse getDepartmentById(Integer id);
}
