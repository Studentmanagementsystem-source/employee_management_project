package com.example.employeeservice.controller;

import com.example.employeeservice.model.Employee;
import com.example.employeeservice.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Employee CRUD endpoints using JPA repository.
 */
@RestController
@RequestMapping("/employees")
@Validated
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // ✅ Get all employees
    @GetMapping
    public ResponseEntity<List<Employee>> listAll() {
        logger.info("Listing all employees");
        return ResponseEntity.ok(repo.findAll());
    }

    // ✅ Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        logger.info("Get employee by id={}", id);
        Employee e = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return ResponseEntity.ok(e);
    }

    // ✅ Create employee
    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody Employee e) {
        logger.info("Creating employee name={}", e.getName());
        repo.save(e);
        return ResponseEntity.ok("Employee created successfully");
    }

    // ✅ Update employee
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @Valid @RequestBody Employee e) {
        logger.info("Updating employee id={}", id);
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existing.setName(e.getName());
        existing.setDepartment(e.getDepartment());
        existing.setPosition(e.getPosition());
        existing.setSalary(e.getSalary());

        repo.save(existing);
        return ResponseEntity.ok("Employee updated successfully");
    }

    // ✅ Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        logger.info("Deleting employee id={}", id);
        repo.deleteById(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }

    // ✅ Group by department
    @GetMapping("/by-department")
    public ResponseEntity<Map<String, List<Employee>>> groupByDepartment() {
        List<Employee> all = repo.findAll();
        Map<String, List<Employee>> grouped = all.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        return ResponseEntity.ok(grouped);
    }

    // ✅ High salary employees
    @GetMapping("/high-salary")
    public ResponseEntity<List<Employee>> highSalary(@RequestParam double min) {
        List<Employee> all = repo.findAll();
        List<Employee> filtered = all.stream()
                .filter(emp -> emp.getSalary() != null && emp.getSalary() > min)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }
}
