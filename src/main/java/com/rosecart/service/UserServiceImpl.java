package com.rosecart.service;

import com.rosecart.dto.ApiResponseDTO;
import com.rosecart.dto.LoginDTO;
import com.rosecart.dto.LoginResponseDTO;
import com.rosecart.dto.RegisterDTO;
import com.rosecart.dto.UserDTO;
import com.rosecart.entity.User;
import com.rosecart.exception.UserNotFoundException;
import com.rosecart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserServiceI {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public ApiResponseDTO register(RegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            return ApiResponseDTO.error("Email already registered!");
        }
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone());
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return ApiResponseDTO.success("Registration successful!", null);
    }

    @Override
    public ApiResponseDTO registerAdmin(RegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            return ApiResponseDTO.error("Email already registered!");
        }
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone());
        user.setRole("ROLE_ADMIN");
        userRepository.save(user);
        return ApiResponseDTO.success("Admin registered!", null);
    }

    @Override
    public LoginResponseDTO login(LoginDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
            .orElseThrow(() ->
                new UserNotFoundException("Email not found!"));

        if (!passwordEncoder.matches(
                dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Incorrect password!");
        }

        return new LoginResponseDTO(
            "Login successful!",
            user.getRole(),
            user.getName(),
            user.getId(),
            true
        );
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
            .stream()
            .map(u -> new UserDTO(
                u.getId(),
                u.getName(),
                u.getEmail(),
                u.getPhone(),
                u.getRole()))
            .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(Long id) {
        User u = userRepository.findById(id)
            .orElseThrow(() ->
                new UserNotFoundException("User not found!"));
        return new UserDTO(
            u.getId(),
            u.getName(),
            u.getEmail(),
            u.getPhone(),
            u.getRole());
    }

    @Override
    public ApiResponseDTO forgotPassword(String email) {
        if (!userRepository.existsByEmail(email)) {
            return ApiResponseDTO.error("Email not registered!");
        }

        String otp = String.valueOf(
            100000 + new Random().nextInt(900000));

        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new UserNotFoundException("User not found!"));

        user.setResetToken(otp);
        user.setResetTokenExpiry(
            System.currentTimeMillis() + (10 * 60 * 1000));
        userRepository.save(user);

        System.out.println("=================================");
        System.out.println("OTP for " + email + " : " + otp);
        System.out.println("=================================");

        return ApiResponseDTO.success(
            "OTP generated! Check Eclipse console.", otp);
    }

    @Override
    public ApiResponseDTO verifyOtp(String email, String otp) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new UserNotFoundException("Email not found!"));

        if (user.getResetToken() == null ||
            !user.getResetToken().equals(otp)) {
            return ApiResponseDTO.error("Invalid OTP!");
        }

        if (System.currentTimeMillis() >
                user.getResetTokenExpiry()) {
            return ApiResponseDTO.error(
                "OTP expired! Please request again.");
        }

        return ApiResponseDTO.success("OTP verified!", null);
    }

    @Override
    public ApiResponseDTO resetPassword(String email,
                                         String otp,
                                         String newPassword) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new UserNotFoundException("Email not found!"));

        if (user.getResetToken() == null ||
            !user.getResetToken().equals(otp)) {
            return ApiResponseDTO.error("Invalid OTP!");
        }

        if (System.currentTimeMillis() >
                user.getResetTokenExpiry()) {
            return ApiResponseDTO.error(
                "OTP expired! Please request again.");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        userRepository.save(user);

        return ApiResponseDTO.success(
            "Password reset successful! Please login.", null);
    }
}