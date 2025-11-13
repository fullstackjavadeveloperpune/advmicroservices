package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.EmployeeRepository;
import com.fullstack.vo.Department;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmployeeService {


    private final EmployeeRepository employeeRepository;

    private final DepartmentClient departmentClient;


    @Override
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public ResponseVO findById(long empId) {

        ResponseVO responseVO = new ResponseVO();

        Employee employee = employeeRepository.findById(empId).orElseThrow(() -> new RecordNotFoundException("Employee ID Does Not Exist"));

        responseVO.setEmployee(employee);

        Department department = departmentClient.findById(employee.getDeptId());

        responseVO.setDepartment(department);

        return responseVO;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee update(long empId, Employee employee) {

        Employee employee1 = findById(empId).getEmployee();

        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpAddress(employee.getEmpAddress());
        employee1.setEmpSalary(employee.getEmpSalary());
        employee1.setEmpContactNumber(employee.getEmpContactNumber());
        return employeeRepository.save(employee1);
    }
}
