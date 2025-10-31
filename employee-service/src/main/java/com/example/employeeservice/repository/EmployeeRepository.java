package com.example.employeeservice.repository;

import com.example.employeeservice.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Employee entity using Spring Data JPA.
 * This automatically provides CRUD operations without manual SQL.
 *
 * Common methods available:
 * - findAll()
 * - findById(Long id)
 * - save(Employee e)
 * - deleteById(Long id)
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Optional: add custom queries if needed, e.g.
    // List<Employee> findByDepartment(String department);
}
