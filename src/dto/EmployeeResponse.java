package dto;

import lombok.Builder;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record EmployeeResponse(
        Long id,
        String fullName,
        Double salary,
        LocalDate hireDate,
        Boolean isActive,
        LocalDateTime createdAt
) {}