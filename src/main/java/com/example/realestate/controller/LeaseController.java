package com.example.realestate.controller;

import com.example.realestate.entity.Lease;

import com.example.realestate.service.LeaseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leases")
public class LeaseController {

    private final LeaseService leaseService;

    public LeaseController(LeaseService leaseService) {
        this.leaseService = leaseService;
    }

    @GetMapping
    public ResponseEntity<List<Lease>> getAll() {
        return ResponseEntity.ok(leaseService.getAllLeases());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lease> getById(@PathVariable Long id) {
        Lease lease = leaseService.getLeaseById(id);
        if (lease == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(lease);
    }

    @PostMapping
    public ResponseEntity<Lease> create(@RequestParam Long propertyId,
                                        @RequestParam Long tenantId,
                                        @Valid @RequestBody Lease lease) {
        Lease created = leaseService.createLease(propertyId, tenantId, lease);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/{id}/end")
    public ResponseEntity<Lease> endLease(@PathVariable Long id) {
        Lease ended = leaseService.endLease(id);
        return ResponseEntity.ok(ended);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        leaseService.deleteLease(id);
        return ResponseEntity.noContent().build();
    }
}
