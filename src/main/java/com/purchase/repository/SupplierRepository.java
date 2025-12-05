package com.purchase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.purchase.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {}


