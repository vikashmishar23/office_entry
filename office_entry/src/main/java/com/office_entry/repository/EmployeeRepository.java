package com.office_entry.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.office_entry.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>  {
	Optional<Employee> findByEmployeeId(String employeeId);

}
