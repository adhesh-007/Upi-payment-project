package com.example.UPIpayment.repository;

import com.example.UPIpayment.model.Transaction;
import com.example.UPIpayment.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findBySenderWalletOrReceiverWallet(Wallet sender, Wallet receiver);
}
