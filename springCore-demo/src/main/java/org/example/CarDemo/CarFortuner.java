package org.example.CarDemo;

public class CarFortuner {

    // define the car engine for car this object initialization
    private final Engine engine = new Engine();

    public void startCar() throws InterruptedException {
        System.out.println("Fortuner is starting");
        this.engine.start();
        System.out.println("Fortuner started");
        System.out.println("_____________");
    }
}
