package com.store.infrastructure.adapter.in.rest.dto.response;

import com.store.domain.model.EmployeeRole;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String document;
    private BigDecimal salaryBase;
    private LocalDate hireDate;
    private EmployeeRole role;
}

