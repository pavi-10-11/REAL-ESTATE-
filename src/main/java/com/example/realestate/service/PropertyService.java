package com.example.realestate.service;

import com.example.realestate.entity.Owner;
import com.example.realestate.entity.Property;

import com.example.realestate.repositories.OwnerRepository;
import com.example.realestate.repositories.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final OwnerRepository ownerRepository;

    public PropertyService(PropertyRepository propertyRepository, OwnerRepository ownerRepository) {
        this.propertyRepository = propertyRepository;
        this.ownerRepository = ownerRepository;
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property getPropertyById(Long id) {
        Optional<Property> optional = propertyRepository.findById(id);
        return optional.orElse(null);
    }

    public Property createProperty(Property property, Long ownerId) {
        if (ownerId != null) {
            Owner owner = ownerRepository.findById(ownerId)
                    .orElseThrow(() -> new RuntimeException("Owner not found with id " + ownerId));
            property.setOwner(owner);
        }
        return propertyRepository.save(property);
    }

    public Property updateProperty(Long id, Property updated) {
        Property existing = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        existing.setTitle(updated.getTitle());
        existing.setAddress(updated.getAddress());
        existing.setCity(updated.getCity());
        existing.setType(updated.getType());
        existing.setRentAmount(updated.getRentAmount());
        return propertyRepository.save(existing);
    }

    public void deleteProperty(Long id) {
        propertyRepository.deleteById(id);
    }
}
