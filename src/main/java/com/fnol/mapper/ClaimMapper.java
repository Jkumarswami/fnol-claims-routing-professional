package com.fnol.mapper;

import com.fnol.dto.ClaimDTO;
import com.fnol.model.Claim;

public class ClaimMapper {

    public static Claim toEntity(ClaimDTO dto) {
        return Claim.builder()
                .claimantName(dto.getClaimantName())
                .policyNumber(dto.getPolicyNumber())
                .claimType(dto.getClaimType())
                .claimAmount(dto.getClaimAmount())
                .build();
    }
}
