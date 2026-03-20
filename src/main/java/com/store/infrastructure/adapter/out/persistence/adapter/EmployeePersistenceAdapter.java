package com.store.infrastructure.adapter.out.persistence.adapter;

import com.store.domain.model.Employee;
import com.store.domain.model.EmployeeRole;
import com.store.domain.port.out.EmployeeRepositoryPort;
import com.store.infrastructure.adapter.out.persistence.mapper.EmployeeEntityMapper;
import com.store.infrastructure.adapter.out.persistence.repository.EmployeeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmployeePersistenceAdapter implements EmployeeRepositoryPort {

    private final EmployeeJpaRepository employeeJpaRepository;
    private final EmployeeEntityMapper mapper;

    @Override
    public Employee save(Employee employee) {
        return mapper.toDomain(employeeJpaRepository.save(mapper.toEntity(employee)));
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employeeJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Employee> findByDocument(String document) {
        return employeeJpaRepository.findByDocument(document).map(mapper::toDomain);
    }

    @Override
    public List<Employee> findAll() {
        return employeeJpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Employee> findByRole(EmployeeRole role) {
        return employeeJpaRepository.findByRole(role).stream().map(mapper::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        employeeJpaRepository.deleteById(id);
    }
}

