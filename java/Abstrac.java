//Abstraction

public class Abstrac {
    public static void main(String[] args) {

        Car car = new elecetricCar();
        car.start();
        car.accelerate();
        car.brake();
        
        System.out.println();

        Car fcar = new fuelCar();
        fcar.start();
        fcar.accelerate();
        fcar.brake();
    }
}

abstract class Car{
    void start(){
        System.out.println("Car started");
    }

    abstract void accelerate();

    abstract void brake();
}


 class fuelCar extends  Car{
    @Override 
    void accelerate(){
        System.out.println("Fuel car is accelerating");
    }

    @Override 
    void brake(){
        System.out.println("Fuel car is braked");
    }
}

class elecetricCar extends Car{
    @Override 
    void accelerate(){
        System.out.println("Electric car is accelerating");
    }

    @Override 
    void  brake(){
        System.out.println("Electric car is braking");
    }
}
