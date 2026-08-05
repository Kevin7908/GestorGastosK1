package com.k1.gestorgastosk1.service;

public interface EmailService {
    void sendEmail(String recipient, String subject, String content);
}
