package com.example.demo.securityproj1.service;

import com.example.demo.securityproj1.entity.Employee;
import com.example.demo.securityproj1.repository.EmployeeRepository;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees()
    {
        //return employeeRepository.findAll();
        return employeeRepository.findAllByOrderByNameDesc();
    }

    public Employee getEmployeeById(Integer id)
    {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee createEmployee(Employee employee)
    {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Integer id, Employee employee)
    {
        return employeeRepository.findById(id).map(employee1 -> {
            employee1.setName(employee.getName());
            employee1.setEmail(employee.getEmail());
            return employeeRepository.save(employee1);
        }).orElse(null);
    }

    public void deleteEmployee(Integer id)
    {
        employeeRepository.deleteById(id);
    }
}
