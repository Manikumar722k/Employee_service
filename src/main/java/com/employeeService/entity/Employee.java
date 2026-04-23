package com.employeeService.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Employee {

	@Id
	private Integer empId;
	private String empName;
	private String empDesignation;
	private Double empSalary;
	private LocalDate createdDate;
	private LocalDate updatedDate;
}
