package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.*;
import com.example.UPIpayment.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/web")
public class WebWalletController {
    private final WalletService walletService;

    public WebWalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet/topup")
    public String topUp(@ModelAttribute @Valid WalletTopUpRequest req,
                        RedirectAttributes redirectAttributes) {
        try {
            walletService.topUpWallet(req.getUserId(), req.getAmount());
            redirectAttributes.addFlashAttribute("message", "✅ Top-up successful!");
            return "redirect:/wallet/topup-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ Error: " + e.getMessage());
            return "redirect:/wallet/topup-page?error=true";
        }
    }

    @PostMapping("/wallet/transfer")
    public String transfer(@ModelAttribute @Valid FundTransferRequest req,
                           RedirectAttributes redirectAttributes) {
        try {
            walletService.transferFunds(req.getSenderUserId(),
                    req.getReceiverWalletNumber(), req.getAmount());
            redirectAttributes.addFlashAttribute("message", "✅ Transfer successful!");
            return "redirect:/wallet/transfer-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ Error: " + e.getMessage());
            return "redirect:/wallet/transfer-page?error=true";
        }
    }

    @PostMapping("/wallet/bill/pay")
    public String payBill(@ModelAttribute @Valid BillPaymentRequest req,
                          RedirectAttributes redirectAttributes) {
        try {
            walletService.payBill(req.getUserId(), req.getBillId());
            redirectAttributes.addFlashAttribute("message", "✅ Bill payment successful!");
            return "redirect:/wallet/billpay-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ Error: " + e.getMessage());
            return "redirect:/wallet/billpay-page?error=true";
        }
    }
}
