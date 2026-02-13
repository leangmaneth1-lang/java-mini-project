package exception;

public class EmployeeNotFoundException extends EmployeeException {

    public EmployeeNotFoundException(Long id) {
        super("Employee with ID " + id + " not found");
    }
}