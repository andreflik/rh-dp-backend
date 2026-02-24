package com.empresa.rhdp.employee.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record EmployeeUpdateRequest(
        @NotBlank @Size(max = 150) String fullName,
        @NotBlank @Email @Size(max = 150) String email,
        LocalDate birthDate,
        @NotNull LocalDate admissionDate,
        @Size(max = 80) String department,
        @Size(max = 80) String jobTitle,
        Boolean active) {
}