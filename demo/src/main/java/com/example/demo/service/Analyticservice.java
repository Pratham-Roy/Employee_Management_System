package com.example.demo.service;

import com.example.demo.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class Analyticservice { // Fixed typo in class name

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 1. Complex Query (Good use of JDBC!)
    public List<Map<String,Object>> getAverageSalary(){
        // Ensure the column name 'designation' matches your DB table column exactly
        String query = "SELECT designation, COUNT(*) as empcount, AVG(salary) as avgsalary FROM employee GROUP BY designation";
        return jdbcTemplate.queryForList(query);
    }

    // 2. Parameterized Query (Fixing the logic error)
    public List<Map<String ,Object>> getEmployeeDetails(int id){
        String query = "SELECT * FROM employee WHERE empid = ?"; // Use ? as a placeholder

        // Pass the value as the second argument
        return jdbcTemplate.queryForList(query, id);
    }

    // 3. Update/Delete Query (Fixing the missing execution)
    public void removeEmployee(int id){
        String query = "DELETE FROM employee WHERE empid = ?"; // Use ? here too

        // distinct method: .update() is for Insert/Update/Delete
        jdbcTemplate.update(query, id);
    }
}