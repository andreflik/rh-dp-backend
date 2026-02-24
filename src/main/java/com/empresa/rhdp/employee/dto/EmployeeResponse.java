package com.empresa.rhdp.employee.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        String fullName,
        String cpf,
        String email,
        LocalDate birthDate,
        LocalDate admissionDate,
        String department,
        String jobTitle,
        Boolean active,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
}