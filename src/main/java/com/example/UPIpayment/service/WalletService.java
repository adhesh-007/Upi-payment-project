package com.example.UPIpayment.service;

import com.example.UPIpayment.exception.InsufficientBalanceException;
import com.example.UPIpayment.exception.ResourceNotFoundException;
import com.example.UPIpayment.model.*;
import com.example.UPIpayment.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final BillRepository billRepository;

    public WalletService(WalletRepository walletRepository, UserRepository userRepository,
                         TransactionRepository transactionRepository, BillRepository billRepository) {
        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
        this.billRepository = billRepository;
    }

    @Transactional
    public Transaction topUpWallet(Long userId, BigDecimal amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Wallet wallet = walletRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found"));

        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);

        Transaction tx = new Transaction();
        tx.setReceiverWallet(wallet);
        tx.setAmount(amount);
        tx.setTransactionType("TOP_UP");
        tx.setStatus("SUCCESS");
        tx.setReferenceNumber("TXN" + UUID.randomUUID().toString().substring(0, 12).toUpperCase());
        tx.setDescription("Wallet top-up");
        return transactionRepository.save(tx);
    }

    @Transactional
    public Transaction transferFunds(Long senderUserId, String receiverWalletNumber, BigDecimal amount) {
        User sender = userRepository.findById(senderUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Sender not found"));
        Wallet senderWallet = walletRepository.findByUser(sender)
                .orElseThrow(() -> new ResourceNotFoundException("Sender wallet not found"));
        Wallet receiverWallet = walletRepository.findByWalletNumber(receiverWalletNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Receiver wallet not found"));

        if (senderWallet.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance for transfer");
        }

        senderWallet.setBalance(senderWallet.getBalance().subtract(amount));
        receiverWallet.setBalance(receiverWallet.getBalance().add(amount));
        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        Transaction tx = new Transaction();
        tx.setSenderWallet(senderWallet);
        tx.setReceiverWallet(receiverWallet);
        tx.setAmount(amount);
        tx.setTransactionType("TRANSFER");
        tx.setStatus("SUCCESS");
        tx.setReferenceNumber("TXN" + UUID.randomUUID().toString().substring(0, 12).toUpperCase());
        tx.setDescription("Fund transfer");
        return transactionRepository.save(tx);
    }

    @Transactional
    public Transaction payBill(Long userId, Long billId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Wallet wallet = walletRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found"));
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));

        if (wallet.getBalance().compareTo(bill.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance to pay bill");
        }

        wallet.setBalance(wallet.getBalance().subtract(bill.getAmount()));
        bill.setStatus("PAID");
        walletRepository.save(wallet);
        billRepository.save(bill);

        Transaction tx = new Transaction();
        tx.setSenderWallet(wallet);
        tx.setAmount(bill.getAmount());
        tx.setTransactionType("BILL_PAYMENT");
        tx.setStatus("SUCCESS");
        tx.setBill(bill);
        tx.setReferenceNumber("TXN" + UUID.randomUUID().toString().substring(0, 12).toUpperCase());
        tx.setDescription("Bill payment: " + bill.getBillerName());
        return transactionRepository.save(tx);
    }
}
