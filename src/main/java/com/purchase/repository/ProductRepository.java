package com.purchase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.purchase.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}


