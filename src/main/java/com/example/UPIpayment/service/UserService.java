package com.example.UPIpayment.service;

import com.example.UPIpayment.dto.UserRegistrationRequest;
import com.example.UPIpayment.exception.DuplicateResourceException;
import com.example.UPIpayment.model.User;
import com.example.UPIpayment.model.Wallet;
import com.example.UPIpayment.repository.UserRepository;
import com.example.UPIpayment.repository.WalletRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, WalletRepository walletRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(UserRegistrationRequest req) {
        // Check if user already exists
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already registered");
        }
        if (userRepository.findByPhone(req.getPhone()).isPresent()) {
            throw new DuplicateResourceException("Phone number already registered");
        }

        // Create user
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPhone(req.getPhone());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setKycStatus("PENDING");
        user.setIsActive(true);
        user = userRepository.save(user);

        // Auto-create wallet for user
        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setWalletNumber("W" + UUID.randomUUID().toString().substring(0, 10).toUpperCase());
        walletRepository.save(wallet);

        return user;
    }
}
