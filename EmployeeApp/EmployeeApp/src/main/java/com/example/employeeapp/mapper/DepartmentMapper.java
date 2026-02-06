package com.example.employeeapp.mapper;

import java.util.stream.Collectors;

import com.example.employeeapp.dto.response.DepartmentResponse;
import com.example.employeeapp.entities.Department;

public class DepartmentMapper {

    public static DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(
                department.getId(),
                department.getName(),
                department.getEmployees()
                        .stream()
                        .map(EmployeeMapper::toResponse)
                        .collect(Collectors.toList())
        );
    }
}
