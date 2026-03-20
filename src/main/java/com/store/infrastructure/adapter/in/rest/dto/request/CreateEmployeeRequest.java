package com.store.infrastructure.adapter.in.rest.dto.request;

import com.store.domain.model.EmployeeRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateEmployeeRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    private String lastName;

    @NotBlank(message = "El documento es obligatorio")
    private String document;

    @NotNull(message = "El salario base es obligatorio")
    @Positive(message = "El salario base debe ser positivo")
    private BigDecimal salaryBase;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    private LocalDate hireDate;

    @NotNull(message = "El rol es obligatorio")
    private EmployeeRole role;
}

