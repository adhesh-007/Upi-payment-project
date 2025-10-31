package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.*;
import com.example.UPIpayment.model.Transaction;
import com.example.UPIpayment.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/wallet")
public class RestWalletController {
    private final WalletService walletService;

    public RestWalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/topup")
    public Transaction topUp(@RequestBody @Valid WalletTopUpRequest req) {
        return walletService.topUpWallet(req.getUserId(), req.getAmount());
    }

    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody @Valid FundTransferRequest req) {
        return walletService.transferFunds(req.getSenderUserId(),
                req.getReceiverWalletNumber(), req.getAmount());
    }

    @PostMapping("/bill/pay")
    public Transaction payBill(@RequestBody @Valid BillPaymentRequest req) {
        return walletService.payBill(req.getUserId(), req.getBillId());
    }
}
