package com.example.UPIpayment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BillPaymentRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Bill ID is required")
    private Long billId;
}
