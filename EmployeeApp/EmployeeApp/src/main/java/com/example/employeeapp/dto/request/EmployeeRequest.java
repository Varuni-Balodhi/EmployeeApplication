package com.example.employeeapp.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmployeeRequest(

        @NotBlank(message = "Employee name must not be blank")
        String name,

        @NotBlank(message = "Email must not be blank")
        @Email(message = "Email should be valid")
        String email,

        @NotNull(message = "Department id must not be null")
        Integer departmentId
) {}
