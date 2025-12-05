package com.purchase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.purchase.entity.Buyer;

public interface BuyerRepository extends JpaRepository<Buyer, Long> {}
