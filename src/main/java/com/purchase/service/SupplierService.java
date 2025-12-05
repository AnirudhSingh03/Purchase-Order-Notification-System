package com.purchase.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.purchase.entity.Supplier;
import com.purchase.repository.SupplierRepository;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository repo;

    @Autowired
    private EmailService emailService;

    public Supplier createSupplier(Supplier s) {
        Supplier saved = repo.save(s);
        emailService.sendMail(saved.getEmail(),
                "Welcome Supplier",
                "Hello " + saved.getName() + ", you are registered.");
        return saved;
    }
}
