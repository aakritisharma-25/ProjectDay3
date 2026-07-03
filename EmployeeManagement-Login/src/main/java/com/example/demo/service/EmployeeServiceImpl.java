package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        employee.setSalary(calculateSalary(employee.getDesignation()));
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    private Double calculateSalary(String designation) {
        if (designation == null) {
            return 0.0;
        }
        switch (designation) {
            case "Programmer":
                return 25000.0;
            case "Manager":
                return 30000.0;
            case "Tester":
                return 20000.0;
            default:
                return 0.0;
        }
    }
}