package com.dannycodes.book_api.security;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Authentication request for login")
public class AuthRequest {

    @Schema(description = "Username", example = "john_doe", required = true)
    private String username;

    @Schema(description = "Password", example = "password123", required = true)
    private String password;

    public AuthRequest() {
    }

    public AuthRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
