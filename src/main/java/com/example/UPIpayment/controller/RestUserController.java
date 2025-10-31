package com.example.UPIpayment.controller;

import com.example.UPIpayment.dto.UserRegistrationRequest;
import com.example.UPIpayment.model.User;
import com.example.UPIpayment.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/api")
public class RestUserController {
    private final UserService userService;

    public RestUserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestBody @Valid UserRegistrationRequest req) {
        return userService.register(req);
    }
}
