package com.example.UPIpayment.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_wallet_id")
    private Wallet senderWallet;

    @ManyToOne
    @JoinColumn(name = "receiver_wallet_id")
    private Wallet receiverWallet;

    @Column(precision = 10, scale = 2)
    private BigDecimal amount;

    private String transactionType; // TOP_UP, TRANSFER, BILL_PAYMENT

    private String status; // SUCCESS, FAILED, PENDING

    private String referenceNumber;

    private String description;

    private LocalDateTime transactionTime = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "bill_id")
    private Bill bill;
}
