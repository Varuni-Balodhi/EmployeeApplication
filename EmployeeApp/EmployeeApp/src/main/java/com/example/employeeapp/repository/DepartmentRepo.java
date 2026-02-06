package com.example.employeeapp.repository;

import com.example.employeeapp.entities.Department;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepo extends JpaRepository<Department, Integer> {

    // Fetch all departments with employees (fixes N+1)
    @Override
    @EntityGraph(attributePaths = "employees")
    List<Department> findAll();

    // Fetch single department with employees
    @Override
    @EntityGraph(attributePaths = "employees")
    Optional<Department> findById(Integer id);
}
