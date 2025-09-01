import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Unique ID for Employee
    
    private String name;  // Employee Name
    private String position;  // Position in the company
    private Double salary;  // Salary of the Employee

    @ManyToOne  // Many Employees can be linked to one Manager
    private Manager manager;  // Reference to the Manager object

    // Default constructor for JPA
    public Employee() {
    }

    // Parameterized constructor
    public Employee(String name, String position, Double salary, Manager manager) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.manager = manager;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', position='" + position + "', salary=" + salary + ", manager=" + manager.getName() + "}";
    }
}
