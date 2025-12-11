package com.example.realestate.service;

import com.example.realestate.entity.Lease;
import com.example.realestate.entity.Payment;

import com.example.realestate.repositories.LeaseRepository;
import com.example.realestate.repositories.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final LeaseRepository leaseRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          LeaseRepository leaseRepository) {
        this.paymentRepository = paymentRepository;
        this.leaseRepository = leaseRepository;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    public List<Payment> getPaymentsByLease(Long leaseId) {
        return paymentRepository.findByLeaseId(leaseId);
    }

    public Payment createPayment(Long leaseId, Payment payment) {
        Lease lease = leaseRepository.findById(leaseId)
                .orElseThrow(() -> new RuntimeException("Lease not found with id: " + leaseId));
        payment.setLease(lease);
        return paymentRepository.save(payment);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}
