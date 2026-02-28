package com.vineet.crud.dao;

import com.vineet.crud.model.Employee;
import java.util.List;

public interface EmployeeDao {
    Employee save(Employee employee);
    Employee findById(Long id);
    List<Employee> findAll();
    Employee update(Employee employee);
    void deleteById(Long id);
}
