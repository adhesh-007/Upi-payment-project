package com.example.UPIpayment.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String billerName; // Electricity, Water, Mobile, etc.

    private String accountNumber;

    @Column(precision = 10, scale = 2)
    private BigDecimal amount;

    private String status; // PENDING, PAID

    private LocalDateTime dueDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
