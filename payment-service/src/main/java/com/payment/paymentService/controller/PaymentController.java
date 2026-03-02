package com.payment.paymentService.controller;

import com.payment.paymentService.dto.PaymentRequest;
import com.payment.paymentService.model.Payment;
import com.payment.paymentService.repo.PaymentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentRepository repo;

    public PaymentController(PaymentRepository repo) {
        this.repo = repo;
    }

    // GET /payments
    @GetMapping
    public List<Payment> getPayments() {
        return repo.findAll();
    }

    // POST /payments/process
    @PostMapping("/process")
    public ResponseEntity<Payment> processPayment(@RequestBody PaymentRequest req) {
        if (req.getOrderId() == null || req.getOrderId().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        if (req.getAmount() <= 0) {
            return ResponseEntity.badRequest().build();
        }
        if (req.getMethod() == null || req.getMethod().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        // simple "processing" logic for lab
        Payment payment = new Payment(
                req.getOrderId(),
                req.getAmount(),
                req.getMethod().trim().toUpperCase(),
                "SUCCESS",
                Instant.now()
        );

        Payment saved = repo.save(payment);
        return ResponseEntity
                .created(URI.create("/payments/" + saved.getId()))
                .body(saved);
    }

    // GET /payments/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPayment(@PathVariable String id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}