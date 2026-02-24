package com.empresa.rhdp.employee.mapper;

import com.empresa.rhdp.employee.dto.*;
import com.empresa.rhdp.employee.model.Employee;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeCreateRequest req) {
        Employee e = new Employee();
        e.setFullName(req.fullName());
        e.setCpf(req.cpf());
        e.setEmail(req.email());
        e.setBirthDate(req.birthDate());
        e.setAdmissionDate(req.admissionDate());
        e.setDepartment(req.department());
        e.setJobTitle(req.jobTitle());
        if (req.active() != null)
            e.setActive(req.active());
        return e;
    }

    public static void applyUpdate(Employee e, EmployeeUpdateRequest req) {
        e.setFullName(req.fullName());
        e.setEmail(req.email());
        e.setBirthDate(req.birthDate());
        e.setAdmissionDate(req.admissionDate());
        e.setDepartment(req.department());
        e.setJobTitle(req.jobTitle());
        if (req.active() != null)
            e.setActive(req.active());
    }

    public static EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(
                e.getId(),
                e.getFullName(),
                e.getCpf(),
                e.getEmail(),
                e.getBirthDate(),
                e.getAdmissionDate(),
                e.getDepartment(),
                e.getJobTitle(),
                e.getActive(),
                e.getCreatedAt(),
                e.getUpdatedAt());
    }
}