package com.example.UPIpayment.repository;

import com.example.UPIpayment.model.Wallet;
import com.example.UPIpayment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser(User user);
    Optional<Wallet> findByWalletNumber(String walletNumber);
}
