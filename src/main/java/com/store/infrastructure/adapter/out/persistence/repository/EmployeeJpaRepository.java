package com.store.infrastructure.adapter.out.persistence.repository;

import com.store.domain.model.EmployeeRole;
import com.store.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeJpaRepository extends JpaRepository<EmployeeEntity, Long> {

    Optional<EmployeeEntity> findByDocument(String document);

    List<EmployeeEntity> findByRole(EmployeeRole role);
}

