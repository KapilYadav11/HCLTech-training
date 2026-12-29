package org.example.emaildemo;

public class EmailSender {
    public void send(String receipt, String message) {
        System.out.println("Sending email to: " + receipt);
        System.out.println("Messag: " + message);
    }
}
