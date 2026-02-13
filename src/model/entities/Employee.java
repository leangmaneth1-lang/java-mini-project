package model.entities;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Employee {

    private Long id;
    private String fullName;
    private Double salary;
    private LocalDate hireDate;
    private Boolean isActive;
    private LocalDateTime createdAt;
}