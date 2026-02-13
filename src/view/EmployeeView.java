package view;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateDto;
import dto.PaginationRequest;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {

    private final static Scanner scanner = new Scanner(System.in);
    private final static DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // ========== INPUT VALIDATION HELPERS ==========

    private String getValidatedStringInput(String prompt, int minLength) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (input.isBlank()) {
                System.out.println(" Input cannot be empty. Please try again.");
                continue;
            }

            if (input.length() < minLength) {
                System.out.println(" Input must be at least " + minLength + " characters. Please try again.");
                continue;
            }

            return input;
        }
    }

    private Double getValidatedDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);
                if (value <= 0) {
                    System.out.println(" Value must be greater than 0. Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid number format. Please enter a valid decimal number.");
            }
        }
    }

    private Long getValidatedLongInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                long value = Long.parseLong(input);
                if (value <= 0) {
                    System.out.println(" ID must be greater than 0. Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid ID format. Please enter a valid number.");
            }
        }
    }

    private Integer getValidatedIntInput(String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value < min) {
                    System.out.println(" Value must be at least " + min + ". Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid number format. Please enter a valid integer.");
            }
        }
    }

    private LocalDate getValidatedDateInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                LocalDate date = LocalDate.parse(input, DATE_FORMATTER);
                return date;
            } catch (DateTimeParseException e) {
                System.out.println(" Invalid date format. Please use yyyy-MM-dd format (e.g., 2024-01-15).");
            }
        }
    }

    private Boolean getValidatedBooleanInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("true") || input.equals("yes") || input.equals("y") || input.equals("1")) {
                return true;
            } else if (input.equals("false") || input.equals("no") || input.equals("n") || input.equals("0")) {
                return false;
            } else {
                System.out.println(" Invalid input. Please enter 'true' or 'false' (or yes/no).");
            }
        }
    }

    // ========== CREATE ==========

    public EmployeeCreateDto displayCreateRequest() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     CREATE NEW EMPLOYEE            ║");
        System.out.println("╚════════════════════════════════════╝");

        String fullName = getValidatedStringInput("[+] Enter Full Name (min 3 chars): ", 3);
        Double salary = getValidatedDoubleInput("[+] Enter Salary ($): ");
        LocalDate hireDate = getValidatedDateInput("[+] Enter Hire Date (yyyy-MM-dd): ");

        return new EmployeeCreateDto(fullName, salary, hireDate);
    }

    // ========== READ ==========

    public PaginationRequest displayPaginationRequest() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     PAGINATION SETTINGS            ║");
        System.out.println("╚════════════════════════════════════╝");

        int offset = getValidatedIntInput("[+] Enter Offset (start from): ", 0);
        int limit = getValidatedIntInput("[+] Enter Limit (records per page): ", 1);

        return new PaginationRequest(offset, limit);
    }

    public Long displayGetByIdRequest() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     GET EMPLOYEE BY ID             ║");
        System.out.println("╚════════════════════════════════════╝");

        return getValidatedLongInput("[+] Enter Employee ID: ");
    }

    // ========== UPDATE ==========

    public EmployeeUpdateDto displayUpdateRequest() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     UPDATE EMPLOYEE                ║");
        System.out.println("╚════════════════════════════════════╝");

        Long id = getValidatedLongInput("[+] Enter Employee ID to update: ");
        String fullName = getValidatedStringInput("[+] Enter New Full Name (min 3 chars): ", 3);
        Double salary = getValidatedDoubleInput("[+] Enter New Salary ($): ");
        LocalDate hireDate = getValidatedDateInput("[+] Enter New Hire Date (yyyy-MM-dd): ");
        Boolean isActive = getValidatedBooleanInput("[+] Is Active (true/false): ");

        return new EmployeeUpdateDto(id, fullName, salary, hireDate, isActive);
    }

    // ========== DELETE ==========

    public Long displayDeleteRequest() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     DELETE EMPLOYEE                ║");
        System.out.println("╚════════════════════════════════════╝");

        return getValidatedLongInput("[+] Enter Employee ID to delete: ");
    }

    // ========== DISPLAY METHODS ==========

    public void displaySingleEmployee(EmployeeResponse response) {
        Table table = new Table(4, BorderStyle.CLASSIC);

        table.addCell(
                " Employee Information ",
                new CellStyle(CellStyle.HorizontalAlign.center),
                4
        );

        table.addCell(" ID ");
        table.addCell(response.id().toString(), 3);

        table.addCell(" Full Name ");
        table.addCell(response.fullName(), 3);

        table.addCell(" Salary ");
        table.addCell("$" + String.format("%.2f", response.salary()), 3);

        table.addCell(" Hire Date ");
        table.addCell(response.hireDate().toString(), 3);

        table.addCell(" Status ");
        table.addCell(response.isActive() ? "Active" : "Inactive", 3);

        table.addCell(" Created At ");
        table.addCell(response.createdAt().toString(), 3);

        System.out.println(table.render());
    }

    public void displayEmployeeTable(List<EmployeeResponse> responses) {
        if (responses.isEmpty()) {
            System.out.println("\n⚠️  No employees found.");
            return;
        }

        Table table = new Table(6, BorderStyle.CLASSIC);

        String[] columns = {"ID", "Full Name", "Salary", "Hire Date", "Status", "Created At"};
        for (String column : columns) {
            table.addCell(column);
        }

        responses.forEach(employee -> {
            table.addCell(employee.id().toString());
            table.addCell(employee.fullName());
            table.addCell("$" + String.format("%.2f", employee.salary()));
            table.addCell(employee.hireDate().toString());
            table.addCell(employee.isActive() ? "Active" : "Inactive");
            table.addCell(employee.createdAt().toLocalDate().toString());
        });

        System.out.println(table.render());
    }

    public void displayPaginationInfo(int offset, int limit, int totalRecords, int totalPages) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" Pagination Info:");
        System.out.println("   Showing: " + offset + " to " + Math.min(offset + limit, totalRecords));
        System.out.println("   Total Records: " + totalRecords);
        System.out.println("   Total Pages: " + totalPages);
        System.out.println("   Current Page: " + ((offset / limit) + 1));
        System.out.println("=".repeat(50));
    }

    public int showMenuAndGetOption() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   EMPLOYEE MANAGEMENT SYSTEM       ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║  1. Create Employee                ║");
        System.out.println("║  2. Get All Employees (Paginated)  ║");
        System.out.println("║  3. Get Employee By ID             ║");
        System.out.println("║  4. Update Employee                ║");
        System.out.println("║  5. Delete Employee                ║");
        System.out.println("║  0. Exit                           ║");
        System.out.println("╚════════════════════════════════════╝");

        return getValidatedIntInput("Choose an option: ", 0);
    }

    public void displaySuccess(String message) {
        System.out.println("\n SUCCESS: " + message);
    }

    public void displayError(String message) {
        System.out.println("\n ERROR: " + message);
    }
}