package com.example.realestate.controller;

import com.example.realestate.entity.Payment;
import com.example.realestate.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        Payment payment = paymentService.getPaymentById(id);
        if (payment == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(payment);
    }

    @GetMapping("/by-lease/{leaseId}")
    public ResponseEntity<List<Payment>> getPaymentsByLease(@PathVariable Long leaseId) {
        return ResponseEntity.ok(paymentService.getPaymentsByLease(leaseId));
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestParam Long leaseId,
                                                 @Valid @RequestBody Payment payment) {
        Payment created = paymentService.createPayment(leaseId, payment);
        return ResponseEntity.ok(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}
