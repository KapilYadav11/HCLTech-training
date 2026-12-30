package org.example.carTighTCoupling;

public class Car {

    private PetrolEngine petrolEngine = new PetrolEngine();

    //Suppose tomorrow you want to use an electric engine.
    //private ElectricEngine engine = new ElectricEngine();


    void startCar(){
        petrolEngine.start();
        System.out.println("Car started");
    }
}
