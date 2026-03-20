package com.store.infrastructure.adapter.out.persistence.mapper;

import com.store.domain.model.Sale;
import com.store.domain.model.SaleDetail;
import com.store.infrastructure.adapter.out.persistence.entity.SaleDetailEntity;
import com.store.infrastructure.adapter.out.persistence.entity.SaleEntity;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class SaleEntityMapper {

    private final EmployeeEntityMapper employeeMapper;
    private final ProductEntityMapper productMapper;

    public SaleEntityMapper(EmployeeEntityMapper employeeMapper, ProductEntityMapper productMapper) {
        this.employeeMapper = employeeMapper;
        this.productMapper = productMapper;
    }

    public Sale toDomain(SaleEntity entity) {
        Sale sale = new Sale();
        sale.setId(entity.getId());
        sale.setDate(entity.getDate());
        sale.setSeller(employeeMapper.toDomain(entity.getSeller()));
        sale.setTotalItems(entity.getTotalItems());
        sale.setTotal(entity.getTotal());

        List<SaleDetail> details = new ArrayList<>();
        for (SaleDetailEntity detailEntity : entity.getDetails()) {
            SaleDetail detail = new SaleDetail();
            detail.setId(detailEntity.getId());
            detail.setProduct(productMapper.toDomain(detailEntity.getProduct()));
            detail.setProductName(detailEntity.getProductName());
            detail.setProductSize(detailEntity.getProductSize());
            detail.setQuantity(detailEntity.getQuantity());
            detail.setUnitPrice(detailEntity.getUnitPrice());
            detail.setSubtotal(detailEntity.getSubtotal());
            details.add(detail);
        }
        sale.setDetails(details);
        return sale;
    }

    public SaleEntity toEntity(Sale sale) {
        SaleEntity entity = new SaleEntity();
        entity.setId(sale.getId());
        entity.setDate(sale.getDate());
        entity.setSeller(employeeMapper.toEntity(sale.getSeller()));
        entity.setTotalItems(sale.getTotalItems());
        entity.setTotal(sale.getTotal());

        List<SaleDetailEntity> details = new ArrayList<>();
        for (SaleDetail detail : sale.getDetails()) {
            SaleDetailEntity detailEntity = new SaleDetailEntity();
            detailEntity.setId(detail.getId());
            detailEntity.setSale(entity);
            detailEntity.setProduct(productMapper.toEntity(detail.getProduct()));
            detailEntity.setProductName(detail.getProductName());
            detailEntity.setProductSize(detail.getProductSize());
            detailEntity.setQuantity(detail.getQuantity());
            detailEntity.setUnitPrice(detail.getUnitPrice());
            detailEntity.setSubtotal(detail.getSubtotal());
            details.add(detailEntity);
        }
        entity.setDetails(details);
        return entity;
    }
}

