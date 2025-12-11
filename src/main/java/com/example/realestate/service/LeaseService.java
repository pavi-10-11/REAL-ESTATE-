package com.example.realestate.service;

import com.example.realestate.entity.Lease;
import com.example.realestate.entity.Property;
import com.example.realestate.entity.Tenant;

import com.example.realestate.repositories.LeaseRepository;
import com.example.realestate.repositories.PropertyRepository;
import com.example.realestate.repositories.TenantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeaseService {

    private final LeaseRepository leaseRepository;
    private final PropertyRepository propertyRepository;
    private final TenantRepository tenantRepository;

    public LeaseService(LeaseRepository leaseRepository,
                        PropertyRepository propertyRepository,
                        TenantRepository tenantRepository) {
        this.leaseRepository = leaseRepository;
        this.propertyRepository = propertyRepository;
        this.tenantRepository = tenantRepository;
    }

    public List<Lease> getAllLeases() {
        return leaseRepository.findAll();
    }

    public Lease getLeaseById(Long id) {
        return leaseRepository.findById(id).orElse(null);
    }

    public Lease createLease(Long propertyId, Long tenantId, Lease lease) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        lease.setProperty(property);
        lease.setTenant(tenant);
        lease.setStatus("ACTIVE");
        return leaseRepository.save(lease);
    }

    public Lease endLease(Long leaseId) {
        Lease lease = leaseRepository.findById(leaseId)
                .orElseThrow(() -> new RuntimeException("Lease not found"));
        lease.setStatus("ENDED");
        lease.setEndDate(LocalDate.now());
        return leaseRepository.save(lease);
    }

    public void deleteLease(Long id) {
        leaseRepository.deleteById(id);
    }
}
