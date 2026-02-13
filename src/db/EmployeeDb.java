package db;

import model.entities.Employee;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {

    private final List<Employee> employeeList;

    public EmployeeDb() {
        employeeList = new ArrayList<>() {{
            add(Employee.builder()
                    .id(1L)
                    .fullName("Reach Naldo")
                    .salary(2000.00)
                    .hireDate(LocalDate.now())
                    .isActive(true)
                    .createdAt(LocalDateTime.now())
                    .build()
            );
            add(Employee.builder()
                    .id(2L)
                    .fullName("Chorvorn")
                    .salary(3000.55)
                    .hireDate(LocalDate.now().minusDays(7))
                    .isActive(true)
                    .createdAt(LocalDateTime.now())
                    .build()
            );
            add(Employee.builder()
                    .id(3L)
                    .fullName("Sothea")
                    .salary(5500.00)
                    .hireDate(LocalDate.now().minusMonths(2))
                    .isActive(true)
                    .createdAt(LocalDateTime.now())
                    .build()
            );
        }};
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }
}