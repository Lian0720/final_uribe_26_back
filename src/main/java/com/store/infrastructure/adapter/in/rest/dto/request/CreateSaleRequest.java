package com.store.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSaleRequest {

    @NotNull(message = "El id del vendedor es obligatorio")
    private Long sellerId;

    private LocalDate date;

    @Valid
    @NotEmpty(message = "La venta debe tener al menos un detalle")
    private List<SaleDetailRequest> details;
}

