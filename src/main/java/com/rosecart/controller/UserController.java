package com.rosecart.controller;

import com.rosecart.dto.ApiResponseDTO;
import com.rosecart.dto.LoginDTO;
import com.rosecart.dto.LoginResponseDTO;
import com.rosecart.dto.RegisterDTO;
import com.rosecart.service.UserServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServiceI userService;

    @PostMapping("/register")
    public ApiResponseDTO register(@RequestBody RegisterDTO dto) {
        return userService.register(dto);
    }

    @PostMapping("/register-admin")
    public ApiResponseDTO registerAdmin(@RequestBody RegisterDTO dto) {
        return userService.registerAdmin(dto);
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginDTO dto) {
        return userService.login(dto);
    }

    @GetMapping("/all")
    public ApiResponseDTO getAllUsers() {
        return ApiResponseDTO.success(
            "All users!", userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ApiResponseDTO getUserById(@PathVariable Long id) {
        return ApiResponseDTO.success(
            "User found!", userService.getUserById(id));
    }

    @PostMapping("/forgot-password")
    public ApiResponseDTO forgotPassword(
            @RequestParam String email) {
        return userService.forgotPassword(email);
    }

    @PostMapping("/verify-otp")
    public ApiResponseDTO verifyOtp(
            @RequestParam String email,
            @RequestParam String otp) {
        return userService.verifyOtp(email, otp);
    }

    @PostMapping("/reset-password")
    public ApiResponseDTO resetPassword(
            @RequestParam String email,
            @RequestParam String otp,
            @RequestParam String newPassword) {
        return userService.resetPassword(
            email, otp, newPassword);
    }
}