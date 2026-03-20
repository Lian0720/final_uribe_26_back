package com.store.application.usecase;

import com.store.domain.exception.BusinessException;
import com.store.domain.exception.ResourceNotFoundException;
import com.store.domain.model.Employee;
import com.store.domain.model.EmployeeRole;
import com.store.domain.port.in.EmployeeUseCase;
import com.store.domain.port.out.EmployeeRepositoryPort;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService implements EmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    @Override
    public Employee create(Employee employee) {
        ensureDocumentIsUnique(employee.getDocument(), null);
        normalize(employee);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee findById(Long id) {
        return employeeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empleado", id));
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> findByRole(EmployeeRole role) {
        return employeeRepository.findByRole(role);
    }

    @Override
    public Employee update(Long id, Employee employee) {
        Employee current = findById(id);
        ensureDocumentIsUnique(employee.getDocument(), id);
        normalize(employee);

        current.setFirstName(employee.getFirstName());
        current.setLastName(employee.getLastName());
        current.setDocument(employee.getDocument());
        current.setSalaryBase(employee.getSalaryBase());
        current.setHireDate(employee.getHireDate());
        current.setRole(employee.getRole());

        return employeeRepository.save(current);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        employeeRepository.deleteById(id);
    }

    private void ensureDocumentIsUnique(String document, Long currentId) {
        employeeRepository.findByDocument(document)
            .filter(found -> !found.getId().equals(currentId))
            .ifPresent(found -> {
                throw new BusinessException("DUPLICATE_DOCUMENT", "Ya existe un empleado con documento " + document);
            });
    }

    private void normalize(Employee employee) {
        employee.setFirstName(employee.getFirstName().trim());
        employee.setLastName(employee.getLastName().trim());
        employee.setDocument(employee.getDocument().trim());
    }
}

