package com.example.demo.repository;

import com.example.demo.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Mark it as a repository bean to be injected
public interface ManagerRepository extends JpaRepository<Manager, Long> {
    // You can add custom queries here if needed
}
