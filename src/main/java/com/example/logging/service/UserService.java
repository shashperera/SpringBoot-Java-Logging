package com.example.logging.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public String processUser(String userId, String requestId) throws Exception {
        logger.info("Starting user processing: userId={}, requestId={}", userId, requestId);
        
        try {
            // Simulate some business logic
            validateUser(userId, requestId);
            enrichUserData(userId, requestId);
            
            logger.info("User processing completed successfully: userId={}, requestId={}", 
                       userId, requestId);
            return "Processed user: " + userId;
            
        } catch (Exception e) {
            logger.error("Failed to process user: userId={}, requestId={}", userId, requestId, e);
            throw e;
        }
    }

    private void validateUser(String userId, String requestId) throws Exception {
        logger.debug("Validating user: userId={}, requestId={}", userId, requestId);
        
        if (userId == null || userId.trim().isEmpty()) {
            logger.warn("User validation failed - empty userId: requestId={}", requestId);
            throw new IllegalArgumentException("Invalid user ID");
        }
        
        if ("test-error".equals(userId)) {
            logger.error("Simulated validation error for userId={}, requestId={}", userId, requestId);
            throw new RuntimeException("Validation failed");
        }
        
        logger.debug("User validation successful: userId={}, requestId={}", userId, requestId);
    }

    private void enrichUserData(String userId, String requestId) {
        logger.debug("Enriching user data: userId={}, requestId={}", userId, requestId);
        
        // Simulate data enrichment
        try {
            Thread.sleep(50);
            logger.debug("User data enrichment completed: userId={}, requestId={}", userId, requestId);
        } catch (InterruptedException e) {
            logger.warn("User data enrichment interrupted: userId={}, requestId={}", userId, requestId);
            Thread.currentThread().interrupt();
        }
    }

    public CompletableFuture<String> processUserAsync(String userId, String requestId) {
        logger.info("Starting async user processing: userId={}, requestId={}", userId, requestId);
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                String result = processUser(userId, requestId);
                logger.info("Async user processing completed: userId={}, requestId={}", userId, requestId);
                return result;
            } catch (Exception e) {
                logger.error("Async user processing failed: userId={}, requestId={}", userId, requestId, e);
                throw new RuntimeException(e);
            }
        });
    }
}
