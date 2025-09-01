package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Mark it as a repository bean to be injected
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // You can add custom queries here if needed (for example, find by position or salary range)

}
