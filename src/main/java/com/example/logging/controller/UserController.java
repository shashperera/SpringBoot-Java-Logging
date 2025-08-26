package com.example.logging.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/users/{userId}")
    public ResponseEntity<String> getUser(@PathVariable String userId) {
        String requestId = UUID.randomUUID().toString();
        
        logger.info("Processing GET request for userId={}, requestId={}", userId, requestId);
        
        try {
            // Simulate some processing
            Thread.sleep(100);
            
            if ("invalid".equals(userId)) {
                logger.warn("Invalid userId provided: userId={}, requestId={}", userId, requestId);
                return ResponseEntity.badRequest().body("Invalid user ID");
            }
            
            logger.info("Successfully retrieved user: userId={}, requestId={}", userId, requestId);
            return ResponseEntity.ok("User: " + userId);
            
        } catch (Exception e) {
            logger.error("Error processing request for userId={}, requestId={}", userId, requestId, e);
            return ResponseEntity.internalServerError().body("Internal server error");
        }
    }

    @PostMapping("/users")
    public ResponseEntity<String> createUser(@RequestBody UserRequest request) {
        String requestId = UUID.randomUUID().toString();
        
        logger.info("Processing POST request to create user: name={}, requestId={}", 
                   request.getName(), requestId);
        
        try {
            // Simulate validation
            if (request.getName() == null || request.getName().trim().isEmpty()) {
                logger.warn("Invalid user creation request - missing name: requestId={}", requestId);
                return ResponseEntity.badRequest().body("Name is required");
            }
            
            // Note: In real app, avoid logging sensitive data like passwords, SSNs, etc.
            logger.debug("User validation successful: name={}, requestId={}", 
                        request.getName(), requestId);
            
            logger.info("User created successfully: name={}, requestId={}", 
                       request.getName(), requestId);
            return ResponseEntity.ok("User created: " + request.getName());
            
        } catch (Exception e) {
            logger.error("Error creating user: name={}, requestId={}", 
                        request.getName(), requestId, e);
            return ResponseEntity.internalServerError().body("Failed to create user");
        }
    }

    // Simple request DTO
    public static class UserRequest {
        private String name;
        private String email;
        
        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}
