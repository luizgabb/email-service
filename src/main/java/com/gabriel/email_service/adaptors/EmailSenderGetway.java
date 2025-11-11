package com.gabriel.email_service.adaptors;

public interface EmailSenderGetway {

    void sendEmail(String to, String subject, String body );

}


