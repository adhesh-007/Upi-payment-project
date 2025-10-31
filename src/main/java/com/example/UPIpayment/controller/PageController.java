package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.*;
import com.example.UPIpayment.model.*;
import com.example.UPIpayment.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class PageController {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public PageController(UserRepository userRepository, WalletRepository walletRepository,
                          TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register-page")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationRequest());
        return "register";
    }

    @GetMapping("/wallet/topup-page")
    public String showTopUpForm(Model model) {
        model.addAttribute("topup", new WalletTopUpRequest());
        return "topup";
    }

    @GetMapping("/wallet/transfer-page")
    public String showTransferForm(Model model) {
        model.addAttribute("transfer", new FundTransferRequest());
        return "transfer";
    }

    @GetMapping("/wallet/billpay-page")
    public String showBillPayForm(Model model) {
        model.addAttribute("billpay", new BillPaymentRequest());
        return "billpay";
    }

    @GetMapping("/transactions/history")
    public String getTransactionHistory(@RequestParam Long userId, Model model) {
        Optional<User> userOpt = userRepository.findById(userId);
        List<Transaction> transactions = List.of();
        if (userOpt.isPresent()) {
            Optional<Wallet> walletOpt = walletRepository.findByUser(userOpt.get());
            if (walletOpt.isPresent()) {
                Wallet wallet = walletOpt.get();
                transactions = transactionRepository.findBySenderWalletOrReceiverWallet(wallet, wallet);
            }
        }
        model.addAttribute("transactions", transactions);
        return "transactions";
    }
}
