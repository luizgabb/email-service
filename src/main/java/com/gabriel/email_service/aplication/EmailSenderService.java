package com.gabriel.email_service.aplication;

import com.gabriel.email_service.adaptors.EmailSenderGetway;
import com.gabriel.email_service.core.EmailSenderUseCase;
import org.springframework.beans.factory.annotation.Autowired;


public class EmailSenderService implements EmailSenderUseCase {

    private final EmailSenderGetway emailSenderGetway;

    @Autowired
    public EmailSenderService(EmailSenderGetway emailGetway){
        this.emailSenderGetway = emailGetway;
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
    this.emailSenderGetway.sendEmail(to, subject, body);
    }
}

