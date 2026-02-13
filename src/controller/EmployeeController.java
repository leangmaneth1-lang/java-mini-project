package controller;

import dto.*;
import exception.EmployeeException;
import model.service.EmployeeService;
import view.EmployeeView;

public class EmployeeController {

    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController(EmployeeView view, EmployeeService service) {
        this.view = view;
        this.service = service;
    }

    // ========== CREATE ==========

    public void create() {
        try {
            EmployeeCreateDto createDto = view.displayCreateRequest();
            EmployeeResponse response = service.createEmployee(createDto);
            view.displaySuccess("Employee created successfully!");
            view.displaySingleEmployee(response);
        } catch (EmployeeException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Unexpected error occurred: " + e.getMessage());
        }
    }

    // ========== READ ==========

    public void displayAllEmployees() {
        try {
            PaginationRequest paginationRequest = view.displayPaginationRequest();
            PaginationResponse<EmployeeResponse> response = service.getAllEmployee(paginationRequest);

            view.displayEmployeeTable(response.data());
            view.displayPaginationInfo(
                    response.offset(),
                    response.limit(),
                    response.totalRecords(),
                    response.totalPages()
            );
        } catch (IllegalArgumentException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Unexpected error occurred: " + e.getMessage());
        }
    }

    public void displayEmployeeById() {
        try {
            Long id = view.displayGetByIdRequest();
            EmployeeResponse response = service.getEmployeeById(id);
            view.displaySingleEmployee(response);
        } catch (EmployeeException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Unexpected error occurred: " + e.getMessage());
        }
    }

    // ========== UPDATE ==========

    public void updateEmployee() {
        try {
            EmployeeUpdateDto updateDto = view.displayUpdateRequest();
            EmployeeResponse response = service.updateEmployee(updateDto);
            view.displaySuccess("Employee updated successfully!");
            view.displaySingleEmployee(response);
        } catch (EmployeeException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Unexpected error occurred: " + e.getMessage());
        }
    }

    // ========== DELETE ==========

    public void deleteEmployee() {
        try {
            Long id = view.displayDeleteRequest();
            service.deleteEmployee(id);
            view.displaySuccess("Employee with ID " + id + " deleted successfully!");
        } catch (EmployeeException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Unexpected error occurred: " + e.getMessage());
        }
    }

    // ========== RUN ==========

    public void run() {
        while (true) {
            int option = view.showMenuAndGetOption();

            switch (option) {
                case 1 -> create();
                case 2 -> displayAllEmployees();
                case 3 -> displayEmployeeById();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 0 -> {
                    System.out.println("\n Thank you for using Employee Management System!");
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> view.displayError("Invalid option. Please choose 0-5.");
            }
        }
    }
}