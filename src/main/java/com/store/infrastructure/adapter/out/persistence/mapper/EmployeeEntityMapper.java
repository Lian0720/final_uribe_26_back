package com.store.infrastructure.adapter.out.persistence.mapper;

import com.store.domain.model.Employee;
import com.store.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import org.springframework.stereotype.Component;

@Component
public class EmployeeEntityMapper {

    public Employee toDomain(EmployeeEntity entity) {
        return new Employee(
            entity.getId(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getDocument(),
            entity.getSalaryBase(),
            entity.getHireDate(),
            entity.getRole()
        );
    }

    public EmployeeEntity toEntity(Employee employee) {
        return new EmployeeEntity(
            employee.getId(),
            employee.getFirstName(),
            employee.getLastName(),
            employee.getDocument(),
            employee.getSalaryBase(),
            employee.getHireDate(),
            employee.getRole()
        );
    }
}

