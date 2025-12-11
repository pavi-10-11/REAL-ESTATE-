package com.example.realestate.service;

import com.example.realestate.entity.Maintenance;
import com.example.realestate.entity.Property;
import com.example.realestate.entity.Tenant;
import com.example.realestate.repositories.MaintenanceRepository;
import com.example.realestate.repositories.PropertyRepository;
import com.example.realestate.repositories.TenantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final PropertyRepository propertyRepository;
    private final TenantRepository tenantRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository,
                              PropertyRepository propertyRepository,
                              TenantRepository tenantRepository) {
        this.maintenanceRepository = maintenanceRepository;
        this.propertyRepository = propertyRepository;
        this.tenantRepository = tenantRepository;
    }

    public List<Maintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    public Maintenance getById(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    public Maintenance create(Long propertyId, Long tenantId, Maintenance request) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found with id " + propertyId));

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found with id " + tenantId));

        request.setProperty(property);
        request.setTenant(tenant);
        request.setStatus("OPEN");

        if (request.getCreatedDate() == null) {
            request.setCreatedDate(LocalDate.now());
        }

        return maintenanceRepository.save(request);
    }

    public Maintenance updateStatus(Long id, String status) {
        Maintenance existing = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found with id " + id));

        existing.setStatus(status);

        if ("COMPLETED".equalsIgnoreCase(status) && existing.getResolvedDate() == null) {
            existing.setResolvedDate(LocalDate.now());
        }

        return maintenanceRepository.save(existing);
    }

    public void delete(Long id) {
        maintenanceRepository.deleteById(id);
    }
}
