package com.office_entry.service;

import org.springframework.stereotype.Service;

import com.office_entry.entity.Employee;
import com.office_entry.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Employee register(Employee emp) {
        return repo.save(emp);
    }
}
