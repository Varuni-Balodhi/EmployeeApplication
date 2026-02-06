package com.example.employeeapp.dto.response;

import java.util.List;

public record DepartmentResponse(
        Integer id,
        String name,
        List<EmployeeResponse> employees
) {}
