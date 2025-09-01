package com.example.demo.entity;

import javax.persistence.*;
import java.util.List;

@Entity
public class Manager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Unique identifier for Manager

    private String name;  // Name of the Manager

    private String department;  // Department that the Manager oversees

    @OneToMany(mappedBy = "manager")  // One Manager has many Employees
    private List<Employee> employees;  // List of employees managed by this Manager

    // Constructor
    public Manager() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    // Override toString() to customize how the Manager object is represented as a string
    @Override
    public String toString() {
        return "Manager{id=" + id + ", name='" + name + "', department='" + department + "'}";
    }
}

