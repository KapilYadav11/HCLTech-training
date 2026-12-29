package org.example.emaildemo;

public class EmailService {
    private final EmailSender emailSender = new EmailSender();
    public void notifyUser(String receipt, String message){
        emailSender.send(receipt, message);
    }
}
