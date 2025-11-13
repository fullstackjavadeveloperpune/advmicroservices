package com.fullstack.controller;

import com.fullstack.entity.Department;
import com.fullstack.service.IDepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/departments")
@Slf4j
@RequiredArgsConstructor
public class DepartmentController {

    private final IDepartmentService departmentService;

    @PostMapping("/save")
    public ResponseEntity<Department> save(@Valid @RequestBody Department department) {
        log.info("@@@@@@@@@Trying to save data for Department: " + department.getDeptName());
        return new ResponseEntity<>(departmentService.save(department), HttpStatus.CREATED);
    }

    @GetMapping("/findbyid/{deptId}")
    public ResponseEntity<Optional<Department>> findById(@PathVariable long deptId) {
        return new ResponseEntity<>(departmentService.findById(deptId), HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Department>> findAll() {
        return new ResponseEntity<>(departmentService.findAll(), HttpStatus.OK);
    }


}
