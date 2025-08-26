# Spring Boot Logging Demo

This is a comprehensive Spring Boot application demonstrating logging best practices with various Spring Boot annotations and features.

## Features Demonstrated

### 1. Spring Boot Annotations Used:
- `@SpringBootApplication` - Main application class
- `@RestController` - REST API endpoints
- `@Service` - Business logic layer
- `@Configuration` - Configuration classes
- `@Component` - Generic Spring component
- `@Aspect` - AOP logging aspect
- `@EventListener` - Application event handling
- `@RequestMapping`, `@GetMapping`, `@PostMapping` - HTTP mapping
- `@PathVariable`, `@RequestBody` - Request parameter binding

### 2. Logging Best Practices:
- ✅ Log at the right level (DEBUG, INFO, WARN, ERROR)
- ✅ Use meaningful log messages
- ✅ Include relevant data (user IDs, request IDs, etc.)
- ✅ Avoid logging sensitive data
- ✅ Use SLF4J logging framework with Logback
- ✅ Log exceptions with stack traces
- ✅ Use asynchronous logging for performance
- ✅ Configure logging levels and thresholds
- ✅ Separate error logs from general logs

### 3. Logging Features:
- Request/Response logging
- Method execution time logging (AOP)
- Async logging for performance
- Log file rotation
- Different log levels for different packages
- Structured logging with correlation IDs

## Project Structure
```
src/
├── main/
│   ├── java/com/example/logging/
│   │   ├── LoggingApplication.java           # Main application
│   │   ├── controller/UserController.java   # REST endpoints with logging
│   │   ├── service/UserService.java         # Business logic with logging
│   │   ├── config/LoggingConfig.java        # Logging configuration
│   │   └── aspect/LoggingAspect.java        # AOP method logging
│   └── resources/
│       ├── application.properties           # App configuration
│       └── logback-spring.xml              # Advanced Logback config
└── logs/                                   # Generated log files
```

## How to Run

1. **Compile the application:**
   ```bash
   mvn clean compile
   ```

2. **Run the Spring Boot application:**
   ```bash
   mvn spring-boot:run
   ```

3. **Or run the compiled jar:**
   ```bash
   mvn clean package
   java -jar target/spring-boot-logging-demo-1.0.0.jar
   ```

## Testing the Application

### 1. Health Check
```bash
curl http://localhost:8080/actuator/health
```

### 2. Test GET endpoint
```bash
curl http://localhost:8080/api/users/john
curl http://localhost:8080/api/users/invalid  # Test error logging
```

### 3. Test POST endpoint
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com"}'
```

### 4. Check logger levels (while app is running)
```bash
curl http://localhost:8080/actuator/loggers
curl http://localhost:8080/actuator/loggers/com.example.logging
```

### 5. Change log level dynamically
```bash
curl -X POST http://localhost:8080/actuator/loggers/com.example.logging \
  -H "Content-Type: application/json" \
  -d '{"configuredLevel":"TRACE"}'
```

## Log Files Generated

- `logs/spring-boot-logging.log` - Main application log (with rotation)
- `logs/error.log` - Error-only log file
- Console output with colored formatting

## Key Logging Concepts Demonstrated

1. **Correlation IDs**: Each request generates a unique ID for tracking
2. **Structured Logging**: Consistent format with relevant context
3. **Performance Logging**: Method execution times via AOP
4. **Error Handling**: Proper exception logging with context
5. **Async Logging**: Non-blocking log writes for better performance
6. **Log Rotation**: Automatic file rotation based on size and time
7. **Different Log Levels**: DEBUG for development, INFO for production
8. **Request Logging**: Automatic HTTP request/response logging

## Configuration Tips

- Adjust log levels in `application.properties`
- Modify Logback configuration in `logback-spring.xml`
- Use Spring Boot Actuator to change log levels at runtime
- Configure different appenders for different environments

## Production Considerations

- Use async logging for high-throughput applications
- Set appropriate log retention policies
- Monitor log file sizes and disk usage
- Use centralized logging systems (ELK, Splunk) in production
- Avoid logging sensitive information (passwords, SSNs, etc.)
- Use appropriate log levels to avoid performance impact
