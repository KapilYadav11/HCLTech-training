package org.example.carLooseCoupling;

@Component
public class PetrolEngine implements Engine{
    public void start(){
        System.out.println("Petrol engine started");
    }
}
