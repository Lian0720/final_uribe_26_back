package com.store.infrastructure.adapter.in.rest.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AnalyticsEmployeeResponse {

    private Long id;

    @JsonProperty("nombres")
    private String firstName;

    @JsonProperty("apellidos")
    private String lastName;

    @JsonProperty("salario_base")
    private BigDecimal salaryBase;

    @JsonProperty("documento")
    private String document;

    @JsonProperty("fecha_ingreso")
    private LocalDate hireDate;
}

