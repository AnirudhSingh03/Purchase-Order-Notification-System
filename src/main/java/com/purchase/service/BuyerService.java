package com.purchase.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.purchase.entity.Buyer;
import com.purchase.repository.BuyerRepository;

@Service
public class BuyerService {

    @Autowired
    private BuyerRepository repo;

    @Autowired
    private EmailService emailService;

    public Buyer createBuyer(Buyer b) {
        Buyer saved = repo.save(b);
        emailService.sendMail(saved.getEmail(),
                "Welcome Buyer",
                "Hello " + saved.getName() + ", you are registered.");
        return saved;
    }
}
