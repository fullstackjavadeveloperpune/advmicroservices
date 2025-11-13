package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.repository.EmployeeRepository;
import com.fullstack.vo.ResponseVO;

import java.util.List;
import java.util.Optional;

public interface IEmployeeService {

    Employee save(Employee employee);

    ResponseVO findById(long empId);

    List<Employee> findAll();

    Employee update(long empId, Employee employee);

    //
     //
     //

}
