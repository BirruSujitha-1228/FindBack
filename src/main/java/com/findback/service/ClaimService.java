
package com.findback.service;

import java.util.List;
import com.findback.entity.Claim;

public interface ClaimService {

    Claim createClaim(Integer itemId, Claim claim);

    List<Claim> getAllClaims();

    
    Claim getClaimById(Integer claimId);

    Claim updateClaimStatus(Integer claimId, String status);



}

