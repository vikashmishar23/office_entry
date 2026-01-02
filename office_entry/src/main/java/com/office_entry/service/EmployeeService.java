package com.office_entry.service;

import org.springframework.stereotype.Service;

import com.office_entry.entity.Employee;
@Service
public interface EmployeeService {
	Employee register(Employee emp);

}
