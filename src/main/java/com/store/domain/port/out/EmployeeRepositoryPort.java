package com.store.domain.port.out;

import com.store.domain.model.Employee;
import com.store.domain.model.EmployeeRole;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepositoryPort {

    Employee save(Employee employee);

    Optional<Employee> findById(Long id);

    Optional<Employee> findByDocument(String document);

    List<Employee> findAll();

    List<Employee> findByRole(EmployeeRole role);

    void deleteById(Long id);
}

