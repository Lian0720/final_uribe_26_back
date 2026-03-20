package com.store.domain.model;

import java.math.BigDecimal;

public class SalesSummary {

    private Long totalSales;
    private Integer totalItemsSold;
    private BigDecimal totalRevenue;
    private BigDecimal averageTicket;

    public SalesSummary() {
    }

    public SalesSummary(Long totalSales, Integer totalItemsSold, BigDecimal totalRevenue, BigDecimal averageTicket) {
        this.totalSales = totalSales;
        this.totalItemsSold = totalItemsSold;
        this.totalRevenue = totalRevenue;
        this.averageTicket = averageTicket;
    }

    public Long getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(Long totalSales) {
        this.totalSales = totalSales;
    }

    public Integer getTotalItemsSold() {
        return totalItemsSold;
    }

    public void setTotalItemsSold(Integer totalItemsSold) {
        this.totalItemsSold = totalItemsSold;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getAverageTicket() {
        return averageTicket;
    }

    public void setAverageTicket(BigDecimal averageTicket) {
        this.averageTicket = averageTicket;
    }
}

