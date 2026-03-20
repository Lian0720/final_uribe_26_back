package com.store.infrastructure.adapter.in.rest;

import com.store.domain.port.in.SaleUseCase;
import com.store.infrastructure.adapter.in.rest.dto.request.CreateSaleRequest;
import com.store.infrastructure.adapter.in.rest.dto.response.SaleResponse;
import com.store.infrastructure.adapter.in.rest.mapper.SaleDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sales")
@RequiredArgsConstructor
@Tag(name = "Ventas", description = "Registro y consulta de ventas")
public class SaleController {

    private final SaleUseCase saleUseCase;
    private final SaleDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar venta")
    public SaleResponse create(@Valid @RequestBody CreateSaleRequest request) {
        return mapper.toResponse(saleUseCase.create(mapper.toDomain(request)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener venta por id")
    public SaleResponse findById(@PathVariable Long id) {
        return mapper.toResponse(saleUseCase.findById(id));
    }

    @GetMapping
    @Operation(summary = "Listar ventas")
    public List<SaleResponse> findAll() {
        return saleUseCase.findAll().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/by-seller/{sellerId}")
    @Operation(summary = "Listar ventas por vendedor")
    public List<SaleResponse> findBySeller(@PathVariable Long sellerId) {
        return saleUseCase.findBySellerId(sellerId).stream().map(mapper::toResponse).toList();
    }
}

