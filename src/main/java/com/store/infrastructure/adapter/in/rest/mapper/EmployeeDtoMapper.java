package com.store.infrastructure.adapter.in.rest.mapper;

import com.store.domain.model.Employee;
import com.store.infrastructure.adapter.in.rest.dto.request.CreateEmployeeRequest;
import com.store.infrastructure.adapter.in.rest.dto.response.AnalyticsEmployeeResponse;
import com.store.infrastructure.adapter.in.rest.dto.response.EmployeeResponse;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDtoMapper {

    public Employee toDomain(CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setDocument(request.getDocument());
        employee.setSalaryBase(request.getSalaryBase());
        employee.setHireDate(request.getHireDate());
        employee.setRole(request.getRole());
        return employee;
    }

    public EmployeeResponse toResponse(Employee employee) {
        return EmployeeResponse.builder()
            .id(employee.getId())
            .firstName(employee.getFirstName())
            .lastName(employee.getLastName())
            .document(employee.getDocument())
            .salaryBase(employee.getSalaryBase())
            .hireDate(employee.getHireDate())
            .role(employee.getRole())
            .build();
    }

    public AnalyticsEmployeeResponse toAnalyticsResponse(Employee employee) {
        return AnalyticsEmployeeResponse.builder()
            .id(employee.getId())
            .firstName(employee.getFirstName())
            .lastName(employee.getLastName())
            .salaryBase(employee.getSalaryBase())
            .document(employee.getDocument())
            .hireDate(employee.getHireDate())
            .build();
    }
}

