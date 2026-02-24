package com.empresa.rhdp.employee.service;

import com.empresa.rhdp.employee.dto.*;
import com.empresa.rhdp.employee.mapper.EmployeeMapper;
import com.empresa.rhdp.employee.repository.EmployeeRepository;
import com.empresa.rhdp.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public EmployeeResponse create(EmployeeCreateRequest req) {
        if (repo.existsByCpf(req.cpf()))
            throw new IllegalArgumentException("CPF já cadastrado");
        if (repo.existsByEmail(req.email()))
            throw new IllegalArgumentException("E-mail já cadastrado");

        var entity = EmployeeMapper.toEntity(req);
        var saved = repo.save(entity);
        return EmployeeMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getById(UUID id) {
        var e = repo.findById(id).orElseThrow(() -> new NotFoundException("Funcionário não encontrado"));
        return EmployeeMapper.toResponse(e);
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> list() {
        return repo.findAll().stream().map(EmployeeMapper::toResponse).toList();
    }

    @Transactional
    public EmployeeResponse update(UUID id, EmployeeUpdateRequest req) {
        var e = repo.findById(id).orElseThrow(() -> new NotFoundException("Funcionário não encontrado"));

        if (!e.getEmail().equalsIgnoreCase(req.email()) && repo.existsByEmail(req.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }

        EmployeeMapper.applyUpdate(e, req);
        var saved = repo.save(e);
        return EmployeeMapper.toResponse(saved);
    }

    @Transactional
    public void delete(UUID id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Funcionário não encontrado");
        repo.deleteById(id);
    }
}