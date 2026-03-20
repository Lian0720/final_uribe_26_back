package com.store.infrastructure.adapter.in.rest;

import com.store.domain.port.in.AnalyticsUseCase;
import com.store.infrastructure.adapter.in.rest.dto.response.AnalyticsEmployeeResponse;
import com.store.infrastructure.adapter.in.rest.dto.response.AnalyticsSaleFlatRowResponse;
import com.store.infrastructure.adapter.in.rest.dto.response.SaleResponse;
import com.store.infrastructure.adapter.in.rest.dto.response.SalesSummaryResponse;
import com.store.infrastructure.adapter.in.rest.mapper.AnalyticsDtoMapper;
import com.store.infrastructure.adapter.in.rest.mapper.EmployeeDtoMapper;
import com.store.infrastructure.adapter.in.rest.mapper.SaleDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@Tag(name = "Analitica", description = "Endpoints pensados para consumo de Python y pandas")
public class AnalyticsController {

    private final AnalyticsUseCase analyticsUseCase;
    private final EmployeeDtoMapper employeeMapper;
    private final SaleDtoMapper saleMapper;
    private final AnalyticsDtoMapper analyticsMapper;

    @GetMapping("/employees")
    @Operation(summary = "Dataset de empleados para analitica")
    public List<AnalyticsEmployeeResponse> employeeDataset() {
        return analyticsUseCase.employeeDataset().stream().map(employeeMapper::toAnalyticsResponse).toList();
    }

    @GetMapping("/sales/summary")
    @Operation(summary = "Resumen general de ventas")
    public SalesSummaryResponse salesSummary() {
        return analyticsMapper.toResponse(analyticsUseCase.salesSummary());
    }

    @GetMapping("/sales/by-date")
    @Operation(summary = "Ventas por rango de fechas")
    public List<SaleResponse> salesByDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return analyticsUseCase.salesByDate(start, end).stream().map(saleMapper::toResponse).toList();
    }

    @GetMapping("/sales/by-seller/{sellerId}")
    @Operation(summary = "Ventas por vendedor")
    public List<SaleResponse> salesBySeller(@PathVariable Long sellerId) {
        return analyticsUseCase.salesBySeller(sellerId).stream().map(saleMapper::toResponse).toList();
    }

    @GetMapping("/sales/flat")
    @Operation(summary = "Ventas aplanadas con formato amigable para CSV o pandas")
    public List<AnalyticsSaleFlatRowResponse> salesFlatRows() {
        return analyticsUseCase.salesFlatRows().stream().map(analyticsMapper::toFlatRowResponse).toList();
    }
}

