package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.repository.Employeerepository; // Make sure this matches your file name exactly (Capital R?)
import com.example.demo.repository.Employeerepository;
import com.example.demo.service.Analyticservice;      // Check if your Service file is Analyticservice or AnalyticsService
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List; // <--- THIS WAS MISSING
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class EmployeeController {

    @Autowired
    private Employeerepository employeerepo;

    @Autowired
    private Analyticservice analyticservice;

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee employee){ // Renamed appEmployee to addEmployee for clarity
        return employeerepo.save(employee);
    }

    @GetMapping("/details/{id}")
    public List<Map<String,Object>> getEmployeeDetails(@PathVariable int id){
        // FIX: Use 'analyticservice' (the object), not 'Analyticservice' (the class)
        return analyticservice.getEmployeeDetails(id);
    }

    @GetMapping("/stats")
    public List<Map<String, Object>> getStats() {
        return analyticservice.getAverageSalary();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        analyticservice.removeEmployee(id);
        return "Employee deleted via JDBC connection";
    }
}