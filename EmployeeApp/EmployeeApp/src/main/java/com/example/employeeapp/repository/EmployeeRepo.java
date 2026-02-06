package com.example.employeeapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employeeapp.entities.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
}