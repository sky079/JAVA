package inheritance.multilevel;

class Vehicle {

    protected String brand = "Toyota";

    void start() {
        System.out.println("Vehicle Started");
    }
}

class Car extends Vehicle {

    protected String model = "Camry";

    void drive() {
        System.out.println("Car Driving");
    }
}

class SportsCar extends Car {

    private int topSpeed = 320;

    void showDetails() {

        System.out.println("Brand     : " + brand);
        System.out.println("Model     : " + model);
        System.out.println("Top Speed : " + topSpeed);

        start();
        drive();
    }
}

public class MultilevelInheritanceDemo {

    public static void main(String[] args) {

        SportsCar sportsCar = new SportsCar();

        sportsCar.showDetails();
    }
}