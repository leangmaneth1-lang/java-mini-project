package model.dao;

import model.entities.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeDao {

    // Create
    Employee save(Employee employee);

    // Read
    List<Employee> getAll();
    Optional<Employee> findById(Long id);

    // Update
    Employee update(Employee employee);

    // Delete
    boolean delete(Long id);

    // Count
    int count();
}