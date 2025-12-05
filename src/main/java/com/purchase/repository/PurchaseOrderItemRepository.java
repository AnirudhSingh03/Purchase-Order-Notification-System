package com.purchase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.purchase.entity.PurchaseOrderItem;

public interface PurchaseOrderItemRepository extends JpaRepository<PurchaseOrderItem, Long> {}


