package com.example.UPIpayment.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class FundTransferRequest {
    @NotNull(message = "Sender User ID is required")
    private Long senderUserId;

    @NotBlank(message = "Receiver wallet number is required")
    private String receiverWalletNumber;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "1.0", message = "Minimum transfer amount is 1")
    private BigDecimal amount;

    private String description;
}
