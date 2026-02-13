package model.dao;

import db.EmployeeDb;
import model.entities.Employee;

import java.util.List;
import java.util.Optional;

public class EmployeeDaoImpl implements EmployeeDao {

    private final EmployeeDb employeeDb;

    public EmployeeDaoImpl(EmployeeDb employeeDb) {
        this.employeeDb = employeeDb;
    }

    @Override
    public Employee save(Employee employee) {
        employeeDb.getEmployeeList().add(employee);
        return employee;
    }

    @Override
    public List<Employee> getAll() {
        return employeeDb.getEmployeeList();
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employeeDb.getEmployeeList().stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst();
    }

    @Override
    public Employee update(Employee employee) {
        Optional<Employee> existingEmployee = findById(employee.getId());

        if (existingEmployee.isPresent()) {
            Employee emp = existingEmployee.get();
            emp.setFullName(employee.getFullName());
            emp.setSalary(employee.getSalary());
            emp.setHireDate(employee.getHireDate());
            emp.setIsActive(employee.getIsActive());
            return emp;
        }

        return null;
    }

    @Override
    public boolean delete(Long id) {
        return employeeDb.getEmployeeList().removeIf(emp -> emp.getId().equals(id));
    }

    @Override
    public int count() {
        return employeeDb.getEmployeeList().size();
    }
}