package service;

import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailNotificationService implements NotificationService {

    private final String username;
    private final String password;

    public EmailNotificationService(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public void sendNotification(String email, String message) {

        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(
                props,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(
                                username,
                                password
                        );
                    }
                }
        );

        try {

            Message mailMessage = new MimeMessage(session);

            mailMessage.setFrom(
                    new InternetAddress(username)
            );

            mailMessage.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(email)
            );

            mailMessage.setSubject(
                    "Food Delivery Order Update"
            );

            mailMessage.setText(message);

            Transport.send(mailMessage);

        } catch (MessagingException e) {

            throw new RuntimeException(
                    "Failed to send email notification",
                    e
            );
        }
    }
}