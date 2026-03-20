package com.store.domain.model;

import java.math.BigDecimal;

public class Product {

    private Long id;
    private String name;
    private String size;
    private String color;
    private String category;
    private BigDecimal unitPrice;
    private Integer stock;

    public Product() {
    }

    public Product(Long id, String name, String size, String color, String category,
                   BigDecimal unitPrice, Integer stock) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.color = color;
        this.category = category;
        this.unitPrice = unitPrice;
        this.stock = stock;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}

