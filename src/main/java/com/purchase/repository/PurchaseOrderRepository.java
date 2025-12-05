package com.purchase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.purchase.entity.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {}


