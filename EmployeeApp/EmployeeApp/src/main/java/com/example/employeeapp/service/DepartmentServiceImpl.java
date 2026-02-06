package com.example.employeeapp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.employeeapp.dto.response.DepartmentResponse;
import com.example.employeeapp.entities.Department;
import com.example.employeeapp.exception.ResourceNotFoundException;
import com.example.employeeapp.mapper.DepartmentMapper;
import com.example.employeeapp.repository.DepartmentRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepo departmentRepository;

    @Override
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::toResponse)
                .toList();
    }

    @Override
    public DepartmentResponse getDepartmentById(Integer id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id " + id)
                );

        return DepartmentMapper.toResponse(department);
    }
}
