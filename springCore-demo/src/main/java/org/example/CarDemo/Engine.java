package org.example.CarDemo;

public class Engine {
    void start() throws InterruptedException {
        System.out.println("Engine 1245 is starting...");
        Thread.sleep(5000);
        System.out.println("Engine 1245 is started....");
    }
}
