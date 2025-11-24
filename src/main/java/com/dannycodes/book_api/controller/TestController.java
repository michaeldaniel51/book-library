package com.dannycodes.book_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
@Tag(name = "Test", description = "Debug endpoints")
public class TestController {

    @Operation(summary = "Test authentication", description = "Returns if you're authenticated")
    @GetMapping("/auth")
    public ResponseEntity<Map<String, String>> testAuth(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        Map<String, String> response = new HashMap<>();

        if (authHeader == null) {
            response.put("status", "No Authorization header");
            response.put("authenticated", "false");
        } else {
            response.put("status", "Authorization header received");
            response.put("header", authHeader);
            response.put("headerLength", String.valueOf(authHeader.length()));

            if (authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                response.put("tokenLength", String.valueOf(token.length()));
                response.put("hasWhitespace", String.valueOf(token.contains(" ")));
                response.put("hasNewline", String.valueOf(token.contains("\n")));
                response.put("tokenStart", token.substring(0, Math.min(20, token.length())));
            }

            response.put("authenticated", "true");
        }

        return ResponseEntity.ok(response);
    }
}