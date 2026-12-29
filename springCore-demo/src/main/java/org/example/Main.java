package org.example;

import org.example.CarDemo.CarFortuner;
import org.example.emaildemo.EmailService;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Hey welcome to DI project");

        CarFortuner toyotaFortuner = new CarFortuner();

        toyotaFortuner.startCar();


        EmailService emailService = new EmailService();
        emailService.notifyUser("support@learnCodeWithKapil.com", "Your toyota fortuner started");
    }
}