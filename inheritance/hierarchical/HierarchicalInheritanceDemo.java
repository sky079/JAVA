package inheritance.hierarchical;

class Vehicle {

    void start() {
        System.out.println("Vehicle Started");
    }
}

class Car extends Vehicle {

    void drive() {
        System.out.println("Car Driving");
    }
}

class Bike extends Vehicle {

    void ride() {
        System.out.println("Bike Riding");
    }
}

class Truck extends Vehicle {

    void loadGoods() {
        System.out.println("Truck Loading Goods");
    }
}

public class HierarchicalInheritanceDemo {

    public static void main(String[] args) {

        Car car = new Car();
        Bike bike = new Bike();
        Truck truck = new Truck();

        car.start();
        car.drive();

        bike.start();
        bike.ride();

        truck.start();
        truck.loadGoods();
    }
}