package com.example.paymentApp.Service;

import com.example.paymentApp.DTO.PaymentRequest;
import com.example.paymentApp.Entity.Transaction;
import com.example.paymentApp.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private TransactionRepository repo;

    @Async
    public void simulateCallback(Long transactionId) {
        try {
            Thread.sleep(5000);
        } catch (Exception ignored) {}

        Transaction txn = repo.findById(transactionId).orElseThrow();
        txn.setStatus("SUCCESS");
        txn.setUpdatedAt(LocalDateTime.now());
        repo.save(txn);
    }

    public Transaction initiate(PaymentRequest req) {
        Transaction t = new Transaction();
        t.setDealerId(req.getDealerId());
        t.setAmount(req.getAmount());
        t.setMethod(req.getMethod());
        t.setStatus("PENDING");

        Transaction saved = repo.save(t);

        simulateCallback(saved.getId());

        return saved;
    }

    public Transaction getStatus(Long id) {
        return repo.findById(id).orElseThrow();
    }
}

