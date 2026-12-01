
package com.findback.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.findback.entity.Claim;
import com.findback.entity.LostItem;
import com.findback.repository.ClaimRepository;
import com.findback.repository.LostItemRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository claimRepository;
    private final LostItemRepository lostItemRepository;

    public ClaimServiceImpl(ClaimRepository claimRepository,
                            LostItemRepository lostItemRepository) {
        this.claimRepository = claimRepository;
        this.lostItemRepository = lostItemRepository;
    }

    @Override
    public Claim createClaim(Integer itemId, Claim claim) {

        LostItem item = lostItemRepository.findById(itemId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Item not found with ID: " + itemId));

        claim.setLostItem(item);
        claim.setStatus("PENDING");

        return claimRepository.save(claim);
    }

    @Override
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    @Override
    public Claim getClaimById(Integer claimId) {
        return claimRepository.findById(claimId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Claim not found with ID: " + claimId));
    }
    
    
    @Override
    public Claim updateClaimStatus(Integer claimId, String status) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Claim not found with ID: " + claimId));

        if (!status.equals("APPROVED") && !status.equals("REJECTED")) {
            throw new IllegalArgumentException(
                    "Status must be APPROVED or REJECTED");
        }
        
        if (!claim.getStatus().equals("PENDING")) {
            throw new IllegalArgumentException(
                    "Only PENDING claims can be approved or rejected");
        }

        claim.setStatus(status);

        return claimRepository.save(claim);
    }
    

    
    
    
}

