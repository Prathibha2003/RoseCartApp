package com.rosecart.dto;

public class LoginResponseDTO {

    private String message;
    private String role;
    private String name;
    private Long userId;
    private boolean success;

    public LoginResponseDTO() {}

    public LoginResponseDTO(String message, String role,
                            String name, Long userId, boolean success) {
        this.message = message;
        this.role    = role;
        this.name    = name;
        this.userId  = userId;
        this.success = success;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
}