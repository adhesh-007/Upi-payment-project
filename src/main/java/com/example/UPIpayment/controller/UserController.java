package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.UserRegistrationRequest;
import com.example.UPIpayment.model.User;
import com.example.UPIpayment.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@ModelAttribute @Valid UserRegistrationRequest req,
                           RedirectAttributes redirectAttributes) {
        try {
            User user = userService.register(req);
            redirectAttributes.addFlashAttribute("message", "Registration successful! User ID: " + user.getId());
            return "redirect:/register-page?success=true";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register-page?error=true";
        }
    }
}
