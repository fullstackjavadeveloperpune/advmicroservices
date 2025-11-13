package com.fullstack.service;

import com.fullstack.entity.Department;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentService implements IDepartmentService {

    private final DepartmentRepository departmentRepository;


    @Override
    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Optional<Department> findById(long deptId) {
        return Optional.ofNullable(departmentRepository.findById(deptId).orElseThrow(() -> new RecordNotFoundException("Department ID Does Not Exist")));
    }

    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }
}


