package org.example.carLooseCoupling;

public class Car {
    private Engine engine;
    Car(Engine engine){
        this.engine = engine;
    }

    void startCar(){
        engine.start();
        System.out.println("Car started");
    }
}
