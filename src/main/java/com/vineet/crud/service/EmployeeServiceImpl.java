package com.vineet.crud.service;

import com.vineet.crud.dao.EmployeeDao;
import com.vineet.crud.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeDao employeeDao;
    
    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }
    
    @Override
    public Employee createEmployee(Employee employee) {
        return employeeDao.save(employee);
    }
    
    @Override
    public Employee getEmployeeById(Long id) {
        return employeeDao.findById(id);
    }
    
    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.findAll();
    }
    
    @Override
    public Employee updateEmployee(Employee employee) {
        return employeeDao.update(employee);
    }
    
    @Override
    public void deleteEmployee(Long id) {
        employeeDao.deleteById(id);
    }
}
