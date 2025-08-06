# Secure Mail OTP - Spring Boot REST API

A simple Spring Boot REST API that generates a random 6-digit OTP and sends it to a user's email address.

## Features

- Generate 6-digit numeric OTP
- Send OTP via email using Gmail SMTP
- Store OTP temporarily in memory
- Comprehensive logging with Log4j2
- Simple REST API endpoint
- Input validation

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Gmail account with App Password enabled

## Setup

1. **Clone or download the project**

2. **Configure Gmail SMTP**
   
   The application is pre-configured with the following Gmail SMTP settings in `src/main/resources/application.properties`:
   ```
   spring.mail.host=smtp.gmail.com
   spring.mail.port=587
   spring.mail.username=jayaprakashreddy.java.1991@gmail.com
   spring.mail.password=0416J@p0416
   spring.mail.properties.mail.smtp.auth=true
   spring.mail.properties.mail.smtp.starttls.enable=true
   ```

   **Important**: For security reasons, you should:
   - Enable 2-factor authentication on your Gmail account
   - Generate an App Password and replace the password in `application.properties`
   - Never commit real passwords to version control

3. **Build and run the application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   The application will start on `http://localhost:8080`

## API Endpoint

### Send OTP
**POST** `/api/otp/send`

**Request Body:**
```
user@example.com
```

**Response:**
```
123456
```

## Testing with cURL

### Send OTP
```bash
curl -X POST http://localhost:8080/api/otp/send \
  -H "Content-Type: text/plain" \
  -d "user@example.com"
```

## Logging

The application uses Log4j2 for logging. Logs are written to:
- Console output
- `logs/application.log` file

Log files are automatically rotated when they reach 10MB and are compressed.

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/securemailotp/
│   │       ├── SecureMailOtpApplication.java
│   │       ├── controller/
│   │       │   └── OtpController.java
│   │       └── service/
│   │           └── OtpService.java
│   └── resources/
│       ├── application.properties
│       └── log4j2.xml
```

## Security Notes

- OTPs are stored in memory only (not persistent)
- OTPs are returned in the response for testing purposes
- In production, consider:
  - Adding OTP expiration
  - Implementing rate limiting
  - Using secure password storage
  - Adding authentication/authorization
  - Using environment variables for sensitive data

## Troubleshooting

1. **Email not sending**: Check Gmail SMTP settings and ensure App Password is correctly configured
2. **Port already in use**: Change `server.port` in `application.properties`
3. **Logs not appearing**: Check if `logs/` directory exists and has write permissions 