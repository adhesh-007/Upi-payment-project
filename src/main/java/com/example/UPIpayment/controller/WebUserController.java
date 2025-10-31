package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.UserRegistrationRequest;
import com.example.UPIpayment.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/web")
public class WebUserController {
    private final UserService userService;

    public WebUserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@ModelAttribute @Valid UserRegistrationRequest req,
                           RedirectAttributes redirectAttributes) {
        try {
            userService.register(req);
            redirectAttributes.addFlashAttribute("message", "✅ Registration successful!");
            return "redirect:/register-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ Error: " + e.getMessage());
            return "redirect:/register-page?error=true";
        }
    }
}
