package model.service;

import dto.*;
import exception.EmployeeException;
import exception.EmployeeNotFoundException;
import exception.InvalidInputException;
import mapper.EmployeeMapper;
import model.dao.EmployeeDao;
import model.entities.Employee;

import java.time.LocalDate;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao dao;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeDao dao, EmployeeMapper mapper) {
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateDto createDto) throws EmployeeException {

        // Business Logic Validation
        if (createDto.fullName() == null || createDto.fullName().isBlank()) {
            throw new InvalidInputException("Full name cannot be blank");
        }

        if (createDto.fullName().length() < 3) {
            throw new InvalidInputException("Full name must be at least 3 characters");
        }

        if (createDto.salary() == null || createDto.salary() <= 0) {
            throw new InvalidInputException("Salary must be greater than 0");
        }

        if (createDto.salary() < 100) {
            throw new InvalidInputException("Salary must be at least $100");
        }

        if (createDto.hireDate() == null) {
            throw new InvalidInputException("Hire date cannot be null");
        }

        if (createDto.hireDate().isAfter(LocalDate.now())) {
            throw new InvalidInputException("Hire date cannot be in the future");
        }

        // Age validation: Employee must be at least 18 years old
        LocalDate eighteenYearsAgo = LocalDate.now().minusYears(18);
        if (createDto.hireDate().isAfter(eighteenYearsAgo)) {
            throw new InvalidInputException("Employee must be at least 18 years old at hire date");
        }

        Employee employee = mapper.fromEmployeeCreateDto(createDto);
        Employee savedEmployee = dao.save(employee);

        return mapper.toEmployeeResponse(savedEmployee);
    }

    @Override
    public PaginationResponse<EmployeeResponse> getAllEmployee(PaginationRequest paginationRequest) {

        List<Employee> allEmployees = dao.getAll();
        int totalRecords = allEmployees.size();

        // Calculate pagination
        int offset = paginationRequest.offset();
        int limit = paginationRequest.limit();

        List<EmployeeResponse> paginatedData = allEmployees.stream()
                .skip(offset)
                .limit(limit)
                .map(mapper::toEmployeeResponse)
                .toList();

        int totalPages = (int) Math.ceil((double) totalRecords / limit);

        return new PaginationResponse<>(
                paginatedData,
                offset,
                limit,
                totalRecords,
                totalPages
        );
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) throws EmployeeException {

        if (id == null || id <= 0) {
            throw new InvalidInputException("Invalid employee ID");
        }

        Employee employee = dao.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        return mapper.toEmployeeResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(EmployeeUpdateDto updateDto) throws EmployeeException {

        // Validation
        if (updateDto.id() == null || updateDto.id() <= 0) {
            throw new InvalidInputException("Invalid employee ID");
        }

        if (updateDto.fullName() == null || updateDto.fullName().isBlank()) {
            throw new InvalidInputException("Full name cannot be blank");
        }

        if (updateDto.fullName().length() < 3) {
            throw new InvalidInputException("Full name must be at least 3 characters");
        }

        if (updateDto.salary() == null || updateDto.salary() <= 0) {
            throw new InvalidInputException("Salary must be greater than 0");
        }

        if (updateDto.salary() < 100) {
            throw new InvalidInputException("Salary must be at least $100");
        }

        if (updateDto.hireDate() == null) {
            throw new InvalidInputException("Hire date cannot be null");
        }

        if (updateDto.hireDate().isAfter(LocalDate.now())) {
            throw new InvalidInputException("Hire date cannot be in the future");
        }

        // Check if employee exists
        dao.findById(updateDto.id())
                .orElseThrow(() -> new EmployeeNotFoundException(updateDto.id()));

        Employee employee = mapper.fromEmployeeUpdateDto(updateDto);
        Employee updatedEmployee = dao.update(employee);

        return mapper.toEmployeeResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) throws EmployeeException {

        if (id == null || id <= 0) {
            throw new InvalidInputException("Invalid employee ID");
        }

        // Check if employee exists
        dao.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        boolean deleted = dao.delete(id);

        if (!deleted) {
            throw new EmployeeException("Failed to delete employee with ID " + id);
        }
    }
}