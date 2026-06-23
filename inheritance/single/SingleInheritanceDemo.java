package inheritance.single;

class Vehicle {

    protected String brand = "Toyota";

    void start() {
        System.out.println("Vehicle Started");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car Started");
    }

    void drive() {
        System.out.println("Car Driving");
    }
}

public class SingleInheritanceDemo {

    public static void main(String[] args) {

        Car car = new Car();

        car.start();
        car.drive();
    }
}