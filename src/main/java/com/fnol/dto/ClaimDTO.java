package com.fnol.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ClaimDTO {

    @NotBlank
    private String claimantName;

    @NotBlank
    private String policyNumber;

    @NotBlank
    private String claimType;

    @NotNull
    @Positive
    private Double claimAmount;
}
