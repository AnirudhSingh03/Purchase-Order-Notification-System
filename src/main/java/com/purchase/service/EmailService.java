package com.purchase.service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // Simple text email
    public void sendMail(String to, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, false); // plain text
            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Error sending mail: " + e.getMessage());
        }
    }

    // HTML email with inline banner image
    public void sendHtmlEmail(String to, String subject, String htmlContent) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true); // HTML

            // Banner image from resources
            File bannerFile = new File("src/main/resources/static/banner.png");
            if (bannerFile.exists()) {
                FileSystemResource banner = new FileSystemResource(bannerFile);
                helper.addInline("bannerImage", banner);
            }

            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Error sending HTML email: " + e.getMessage());
        }
    }
}
