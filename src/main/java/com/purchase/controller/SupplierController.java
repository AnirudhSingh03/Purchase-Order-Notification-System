package com.purchase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.purchase.entity.Supplier;
import com.purchase.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService service;

    @PostMapping
    public Supplier create(@RequestBody Supplier s) {
        return service.createSupplier(s);
    }
}


