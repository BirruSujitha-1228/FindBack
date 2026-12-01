
package com.findback.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.findback.entity.Claim;
import com.findback.service.ClaimService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping("/{itemId}")
    public Claim createClaim(
            @PathVariable Integer itemId,
            @Valid @RequestBody Claim claim) {

        return claimService.createClaim(itemId, claim);
    }

    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }

    @GetMapping("/{claimId}")
    public Claim getClaimById(@PathVariable Integer claimId) {
        return claimService.getClaimById(claimId);
    }
    
    @PatchMapping("/{claimId}/status")
    public Claim updateClaimStatus(
            @PathVariable Integer claimId,
            @RequestParam String status) {

        return claimService.updateClaimStatus(claimId, status);
    }
}

