package com.store.infrastructure.adapter.in.rest;

import com.store.domain.model.Employee;
import com.store.domain.model.EmployeeRole;
import com.store.domain.port.in.EmployeeUseCase;
import com.store.infrastructure.adapter.in.rest.dto.request.CreateEmployeeRequest;
import com.store.infrastructure.adapter.in.rest.dto.response.EmployeeResponse;
import com.store.infrastructure.adapter.in.rest.mapper.EmployeeDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Tag(name = "Empleados", description = "Gestion de empleados y roles")
public class EmployeeController {

    private final EmployeeUseCase employeeUseCase;
    private final EmployeeDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear empleado")
    public EmployeeResponse create(@Valid @RequestBody CreateEmployeeRequest request) {
        return mapper.toResponse(employeeUseCase.create(mapper.toDomain(request)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener empleado por id")
    public EmployeeResponse findById(@PathVariable Long id) {
        return mapper.toResponse(employeeUseCase.findById(id));
    }

    @GetMapping
    @Operation(summary = "Listar empleados")
    public List<EmployeeResponse> findAll(@RequestParam(required = false) EmployeeRole role) {
        List<Employee> employees = role == null
            ? employeeUseCase.findAll()
            : employeeUseCase.findByRole(role);
        return employees.stream().map(mapper::toResponse).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar empleado")
    public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody CreateEmployeeRequest request) {
        return mapper.toResponse(employeeUseCase.update(id, mapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar empleado")
    public void delete(@PathVariable Long id) {
        employeeUseCase.delete(id);
    }
}

