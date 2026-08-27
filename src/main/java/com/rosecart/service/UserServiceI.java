package com.rosecart.service;

import com.rosecart.dto.ApiResponseDTO;
import com.rosecart.dto.LoginDTO;
import com.rosecart.dto.LoginResponseDTO;
import com.rosecart.dto.RegisterDTO;
import com.rosecart.dto.UserDTO;
import java.util.List;

public interface UserServiceI {

    ApiResponseDTO register(RegisterDTO registerDTO);
    ApiResponseDTO registerAdmin(RegisterDTO registerDTO);
    LoginResponseDTO login(LoginDTO loginDTO);
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long id);

    // forgot password
    ApiResponseDTO forgotPassword(String email);
    ApiResponseDTO verifyOtp(String email, String otp);
    ApiResponseDTO resetPassword(String email,
                                  String otp,
                                  String newPassword);
}