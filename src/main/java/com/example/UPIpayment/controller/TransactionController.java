package com.example.UPIpayment.controller;

import com.example.UPIpayment.model.*;
import com.example.UPIpayment.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public TransactionController(UserRepository userRepository,
                                 WalletRepository walletRepository,
                                 TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/history/{userId}")
    public List<Transaction> getTransactionHistory(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Wallet wallet = walletRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
        return transactionRepository.findBySenderWalletOrReceiverWallet(wallet, wallet);
    }
}
