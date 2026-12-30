package org.example;

import org.example.CarDemo.CarFortuner;
import org.example.carLooseCoupling.Engine;
import org.example.carLooseCoupling.PetrolEngine;
import org.example.cardemoDependency.Car;
import org.example.emaildemo.EmailService;

public class Main {

    public static void main(String[] args) throws InterruptedException {

       // System.out.println("Hey welcome to DI project");
        // CarFortuner toyotaFortuner = new CarFortuner();
        //toyotaFortuner.startCar();


        //EmailService emailService = new EmailService();
        //emailService.notifyUser("support@learnCodeWithKapil.com", "Your toyota fortuner started");




        // from here cardemoDependency code
        //Car car = new Car();
        //car.startCar();


        // understanding tight coupling
        //Car car = new Car();
        //car.startCar();



        // understanding tight coupling
        Engine engine = new PetrolEngine();
        Car car = new Car(engine);
        car.startCar();
    }
}