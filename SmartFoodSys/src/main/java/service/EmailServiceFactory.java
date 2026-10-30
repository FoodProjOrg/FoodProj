package service;

import io.github.cdimascio.dotenv.Dotenv;

public class EmailServiceFactory {

    public static NotificationService createEmailNotificationService() {

        Dotenv dotenv = Dotenv.load();

        String username = dotenv.get("EMAIL_USERNAME");
        String password = dotenv.get("EMAIL_PASSWORD");

        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            throw new IllegalStateException(
                    "Email configuration is missing"
            );
        }

        return new EmailNotificationService(
                username,
                password
        );
    }
}