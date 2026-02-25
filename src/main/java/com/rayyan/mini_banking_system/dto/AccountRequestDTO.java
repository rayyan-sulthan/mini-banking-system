package com.rayyan.mini_banking_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRequestDTO {

    @NotBlank(message = "Account holder name is required")
    private String holderName;

    @Positive(message = "Initial balance must be greater than 0")
    private BigDecimal initialBalance;
}