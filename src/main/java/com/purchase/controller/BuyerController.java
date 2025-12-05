package com.purchase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.purchase.entity.Buyer;
import com.purchase.service.BuyerService;

@RestController
@RequestMapping("/api/buyers")
public class BuyerController {

    @Autowired
    private BuyerService service;

    @PostMapping
    public Buyer create(@RequestBody Buyer b) {
        return service.createBuyer(b);
    }
}
