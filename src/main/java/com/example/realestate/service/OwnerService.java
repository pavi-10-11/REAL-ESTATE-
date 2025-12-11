package com.example.realestate.service;

import com.example.realestate.entity.Owner;

import com.example.realestate.repositories.OwnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public List<Owner> getAllOwners() {
        return ownerRepository.findAll();
    }

    public Owner getOwnerById(Long id) {
        return ownerRepository.findById(id).orElse(null);
    }

    public Owner createOwner(Owner owner) {
        return ownerRepository.save(owner);
    }

    public Owner updateOwner(Long id, Owner updatedOwner) {
        Owner existing = ownerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found with id: " + id));

        existing.setName(updatedOwner.getName());
        existing.setEmail(updatedOwner.getEmail());
        existing.setPhone(updatedOwner.getPhone());

        return ownerRepository.save(existing);
    }

    public void deleteOwner(Long id) {
        ownerRepository.deleteById(id);
    }
}
