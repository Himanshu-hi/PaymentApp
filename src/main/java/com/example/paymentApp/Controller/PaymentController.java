package com.example.paymentApp.Controller;

import com.example.paymentApp.DTO.PaymentRequest;
import com.example.paymentApp.Entity.Transaction;
import com.example.paymentApp.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping("/initiate")
    public ResponseEntity<?> initiate(@RequestBody PaymentRequest req) {
        Transaction txn = service.initiate(req);

        return ResponseEntity.ok(
                Map.of(
                        "transactionId", txn.getId(),
                        "status", txn.getStatus(),
                        "message", "Payment initiated and status will auto-update"
                )
        );
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<?> status(@PathVariable Long id) {
        Transaction txn = service.getStatus(id);
        return ResponseEntity.ok(
                Map.of(
                        "transactionId", txn.getId(),
                        "status", txn.getStatus()
                )
        );
    }
}

