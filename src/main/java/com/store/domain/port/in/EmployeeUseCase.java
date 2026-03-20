package com.store.domain.port.in;

import com.store.domain.model.Employee;
import com.store.domain.model.EmployeeRole;
import java.util.List;

public interface EmployeeUseCase {

    Employee create(Employee employee);

    Employee findById(Long id);

    List<Employee> findAll();

    List<Employee> findByRole(EmployeeRole role);

    Employee update(Long id, Employee employee);

    void delete(Long id);
}

