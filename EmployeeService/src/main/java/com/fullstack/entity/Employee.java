package com.fullstack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.mail.MailException;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long empId;

    @Size(min = 2, message = "Employee Name should be 2 characters")
    private String empName;

    @NotNull(message = "Employee Address Should not be null")
    private String empAddress;

    @Range(min = 1000000000, max = 9999999999L, message = "Employee Contact Number Must be 10 Digit")
    private long empContactNumber;

    private LocalDate empDOB;

    private double empSalary;

    private long deptId;

}
