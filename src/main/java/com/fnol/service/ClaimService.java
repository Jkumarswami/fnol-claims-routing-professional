package com.fnol.service;

import com.fnol.model.Claim;
import com.fnol.repository.ClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final ClaimRepository repository;
    private final RoutingService routingService;

    public Claim createClaim(Claim claim) {
        String team = routingService.routeClaim(claim.getClaimType(), claim.getClaimAmount());
        claim.setRoutedTo(team);
        return repository.save(claim);
    }
}
