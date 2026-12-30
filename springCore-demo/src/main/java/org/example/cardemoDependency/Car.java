package org.example.cardemoDependency;

public class Car {
    public void startCar(){
        Engine engine = new Engine();
        engine.start();
        System.out.println("Car is ready");
    }
}
