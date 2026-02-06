package com.example.employeeapp.mapper;

import com.example.employeeapp.dto.response.EmployeeResponse;
import com.example.employeeapp.entities.Employee;

public class EmployeeMapper {

    public static EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail()
        );
    }
}
