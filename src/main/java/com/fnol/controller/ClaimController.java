package com.fnol.controller;

import com.fnol.dto.ClaimDTO;
import com.fnol.mapper.ClaimMapper;
import com.fnol.model.Claim;
import com.fnol.service.ClaimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    @PostMapping
    public Claim createClaim(@Valid @RequestBody ClaimDTO dto) {
        return claimService.createClaim(ClaimMapper.toEntity(dto));
    }
}
