package model.service;

import dto.*;
import exception.EmployeeException;

public interface EmployeeService {

    // Create
    EmployeeResponse createEmployee(EmployeeCreateDto createDto) throws EmployeeException;

    // Read
    PaginationResponse<EmployeeResponse> getAllEmployee(PaginationRequest paginationRequest);
    EmployeeResponse getEmployeeById(Long id) throws EmployeeException;

    // Update
    EmployeeResponse updateEmployee(EmployeeUpdateDto updateDto) throws EmployeeException;

    // Delete
    void deleteEmployee(Long id) throws EmployeeException;
}