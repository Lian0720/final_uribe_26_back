package com.store.application.usecase;

import com.store.domain.model.AnalyticsSaleFlatRow;
import com.store.domain.model.Employee;
import com.store.domain.model.Sale;
import com.store.domain.model.SaleDetail;
import com.store.domain.model.SalesSummary;
import com.store.domain.port.in.AnalyticsUseCase;
import com.store.domain.port.out.EmployeeRepositoryPort;
import com.store.domain.port.out.SaleRepositoryPort;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService implements AnalyticsUseCase {

    private final EmployeeRepositoryPort employeeRepository;
    private final SaleRepositoryPort saleRepository;

    @Override
    public List<Employee> employeeDataset() {
        return employeeRepository.findAll();
    }

    @Override
    public SalesSummary salesSummary() {
        List<Sale> sales = saleRepository.findAll();
        BigDecimal totalRevenue = sales.stream()
            .map(Sale::getTotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        int totalItems = sales.stream()
            .map(Sale::getTotalItems)
            .reduce(0, Integer::sum);
        BigDecimal averageTicket = sales.isEmpty()
            ? BigDecimal.ZERO
            : totalRevenue.divide(BigDecimal.valueOf(sales.size()), 2, RoundingMode.HALF_UP);

        return new SalesSummary((long) sales.size(), totalItems, totalRevenue, averageTicket);
    }

    @Override
    public List<Sale> salesByDate(LocalDate start, LocalDate end) {
        return saleRepository.findByDateBetween(start, end);
    }

    @Override
    public List<Sale> salesBySeller(Long sellerId) {
        return saleRepository.findBySellerId(sellerId);
    }

    @Override
    public List<AnalyticsSaleFlatRow> salesFlatRows() {
        List<AnalyticsSaleFlatRow> rows = new ArrayList<>();

        for (Sale sale : saleRepository.findAll()) {
            for (SaleDetail detail : sale.getDetails()) {
                AnalyticsSaleFlatRow row = new AnalyticsSaleFlatRow();
                row.setSaleId(sale.getId());
                row.setDate(sale.getDate());
                row.setSellerId(sale.getSeller().getId());
                row.setSellerFirstName(sale.getSeller().getFirstName());
                row.setSellerLastName(sale.getSeller().getLastName());
                row.setSellerDocument(sale.getSeller().getDocument());
                row.setDetailId(detail.getId());
                row.setProductId(detail.getProduct().getId());
                row.setProductName(detail.getProductName());
                row.setSize(detail.getProductSize());
                row.setQuantity(detail.getQuantity());
                row.setUnitPrice(detail.getUnitPrice());
                row.setProductTotal(detail.getSubtotal());
                row.setTotalProductsSold(sale.getTotalItems());
                row.setTotalToPay(sale.getTotal());
                rows.add(row);
            }
        }

        return rows;
    }
}

