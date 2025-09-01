package com.example.demo.service;

import com.example.demo.entity.Manager;
import com.example.demo.repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ManagerService {

    @Autowired
    private ManagerRepository managerRepository;

    // Get all managers
    public List<Manager> getAllManagers() {
        return managerRepository.findAll();
    }

    // Get manager by id
    public Manager getManagerById(Long id) {
        Optional<Manager> manager = managerRepository.findById(id);
        return manager.orElse(null);
    }

    // Save new manager
    public Manager saveManager(Manager manager) {
        return managerRepository.save(manager);
    }

    // Update manager
    public Manager updateManager(Long id, Manager managerDetails) {
        return managerRepository.findById(id).map(manager -> {
            manager.setName(managerDetails.getName());
            manager.setDepartment(managerDetails.getDepartment());
            return managerRepository.save(manager);
        }).orElse(null);
    }

    // Delete manager
    public boolean deleteManager(Long id) {
        if (managerRepository.existsById(id)) {
            managerRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
