package com.store.domain.port.in;

import com.store.domain.model.AnalyticsSaleFlatRow;
import com.store.domain.model.Employee;
import com.store.domain.model.Sale;
import com.store.domain.model.SalesSummary;
import java.time.LocalDate;
import java.util.List;

public interface AnalyticsUseCase {

    List<Employee> employeeDataset();

    SalesSummary salesSummary();

    List<Sale> salesByDate(LocalDate start, LocalDate end);

    List<Sale> salesBySeller(Long sellerId);

    List<AnalyticsSaleFlatRow> salesFlatRows();
}

