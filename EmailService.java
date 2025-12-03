package com.mahin.springBoot.email;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    //single mail send

    @Async
    public void sendMail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            message.setFrom("mhm610808@gmail.com");
            mailSender.send(message);
            System.out.println("Email sent to:" + to);
        } catch (Exception e) {
            System.out.println("Error:" + e.getMessage());
        }
    }

    //multiple send mail using loop one by one
    @Async
    public void sendToMultipleReceivers(List<String> receivers, String subject, String body) {
        for (String to : receivers) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(to);
                message.setSubject(subject);
                message.setText(body);
                message.setFrom("mhm610808@gmail.com");
                mailSender.send(message);
                System.out.println("Email sent to:" + to);
            } catch (Exception e) {
                System.out.println("Error sending to " + to + ": " + e.getMessage());
            }
        }
    }

    //Multiple reciver (same email to all)
    @Async
    public void sendToAllInOneMail(String[] receivers, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(receivers);
            message.setSubject(subject);
            message.setText(body);
            message.setFrom("YOUR_EMAIL@gmail.com");

            mailSender.send(message);
            System.out.println("One email sent to all receivers!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


