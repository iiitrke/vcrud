package com.vineet.crud.dao;

import com.vineet.crud.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {
    
    private final JdbcTemplate jdbcTemplate;
    
    public EmployeeDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    private final RowMapper<Employee> rowMapper = (rs, rowNum) -> 
        new Employee(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("department")
        );
    
    @Override
    public Employee save(Employee employee) {
        String sql = "INSERT INTO employee (name, email, department) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getDepartment());
            return ps;
        }, keyHolder);
        
        employee.setId(keyHolder.getKey().longValue());
        return employee;
    }
    
    @Override
    public Employee findById(Long id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }
    
    @Override
    public List<Employee> findAll() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, rowMapper);
    }
    
    @Override
    public Employee update(Employee employee) {
        String sql = "UPDATE employee SET name = ?, email = ?, department = ? WHERE id = ?";
        jdbcTemplate.update(sql, employee.getName(), employee.getEmail(), 
                           employee.getDepartment(), employee.getId());
        return employee;
    }
    
    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
