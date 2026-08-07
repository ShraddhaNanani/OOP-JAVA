/*
    Write a Java program to create an abstract class Vehicle with abstract methods 
startEngine() and stopEngine(). Create subclasses Car and Motorcycle that extend the 
Vehicle class and implement the respective methods to start and stop the engines for 
each vehicle type.
*/

abstract class Vehicle{
    abstract void startEngine();
    abstract void stopEngine();
}

class Car extends Vehicle{
    void startEngine(){
        System.out.println("startEngine method call from Car class");
    }

    void stopEngine(){
        System.out.println("stopEngine method call from Car class");
    }
}

class Motorcycle extends Vehicle{
    void startEngine(){
        System.out.println("startEngine method call from Motorcycle class");
    }

    void stopEngine(){
        System.out.println("stopEngine method call from Motorcycle class");
    }
}

public class B1 {
    public static void main(String[] args){
        Car c = new Car();
        c.startEngine();
        c.stopEngine();

        Motorcycle m = new Motorcycle();
        m.startEngine();
        m.stopEngine();
    }
}
