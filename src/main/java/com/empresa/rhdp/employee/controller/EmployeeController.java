package com.empresa.rhdp.employee.controller;

import com.empresa.rhdp.employee.dto.*;
import com.empresa.rhdp.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeCreateRequest req) {
        var created = service.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public EmployeeResponse get(@PathVariable("id") UUID id) {
        return service.getById(id);
    }

    @GetMapping
    public List<EmployeeResponse> list() {
        return service.list();
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable("id") UUID id, @Valid @RequestBody EmployeeUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") UUID id) {
        service.delete(id);
    }
}