package mapper;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateDto;
import model.entities.Employee;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

public class EmployeeMapper {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    public Employee fromEmployeeCreateDto(EmployeeCreateDto createDto) {
        return Employee.builder()
                .id(ID_GENERATOR.getAndIncrement())
                .fullName(createDto.fullName())
                .salary(createDto.salary())
                .hireDate(createDto.hireDate())
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .build();
    }

    public Employee fromEmployeeUpdateDto(EmployeeUpdateDto updateDto) {
        return Employee.builder()
                .id(updateDto.id())
                .fullName(updateDto.fullName())
                .salary(updateDto.salary())
                .hireDate(updateDto.hireDate())
                .isActive(updateDto.isActive())
                .build();
    }

    public EmployeeResponse toEmployeeResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .fullName(employee.getFullName())
                .salary(employee.getSalary())
                .hireDate(employee.getHireDate())
                .isActive(employee.getIsActive())
                .createdAt(employee.getCreatedAt())
                .build();
    }
}