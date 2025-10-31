package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.*;
import com.example.UPIpayment.model.Transaction;
import com.example.UPIpayment.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api/wallet")
public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/topup")
    public String topUp(@ModelAttribute @Valid WalletTopUpRequest req,
                        RedirectAttributes redirectAttributes) {
        try {
            Transaction tx = walletService.topUpWallet(req.getUserId(), req.getAmount());
            redirectAttributes.addFlashAttribute("message",
                    "Top-up successful! Reference: " + tx.getReferenceNumber());
            return "redirect:/wallet/topup-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/wallet/topup-page?error=true";
        }
    }

    @PostMapping("/transfer")
    public String transfer(@ModelAttribute @Valid FundTransferRequest req,
                           RedirectAttributes redirectAttributes) {
        try {
            Transaction tx = walletService.transferFunds(req.getSenderUserId(),
                    req.getReceiverWalletNumber(), req.getAmount());
            redirectAttributes.addFlashAttribute("message",
                    "Transfer successful! Reference: " + tx.getReferenceNumber());
            return "redirect:/wallet/transfer-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/wallet/transfer-page?error=true";
        }
    }

    @PostMapping("/bill/pay")
    public String payBill(@ModelAttribute @Valid BillPaymentRequest req,
                          RedirectAttributes redirectAttributes) {
        try {
            Transaction tx = walletService.payBill(req.getUserId(), req.getBillId());
            redirectAttributes.addFlashAttribute("message",
                    "Bill payment successful! Reference: " + tx.getReferenceNumber());
            return "redirect:/wallet/billpay-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/wallet/billpay-page?error=true";
        }
    }
}
