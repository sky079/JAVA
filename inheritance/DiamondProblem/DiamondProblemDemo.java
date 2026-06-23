package inheritance.DiamondProblem;

/*
 * ==========================================================
 * DIAMOND PROBLEM IN JAVA
 * ==========================================================
 *
 * Java has two Diamond Problem scenarios:
 *
 * 1. Theoretical Diamond Problem with Classes
 *    (Prevented by Java)
 *
 * 2. Practical Diamond Problem with Interfaces
 *    (Allowed, but must be resolved explicitly)
 *
 * ==========================================================
 */


/* ==========================================================
 * PART 1 : DIAMOND PROBLEM WITH CLASSES
 * ==========================================================
 *
 *            Vehicle
 *            /    \
 *           /      \
 *         Car     Truck
 *           \      /
 *            \    /
 *        HybridVehicle
 *
 * If Java allowed:
 *
 * class HybridVehicle extends Car, Truck
 *
 * then HybridVehicle would inherit two copies of
 * Vehicle through different paths.
 *
 * Ambiguity:
 *
 * HybridVehicle hv = new HybridVehicle();
 * hv.start();
 *
 * Which start() should execute?
 *
 * Car.start()   ?
 * Truck.start() ?
 *
 * Java solves this problem by completely
 * disallowing multiple inheritance of classes.
 *
 * ==========================================================
 */

class Vehicle {

    void start() {
        System.out.println("Vehicle Started");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car Started");
    }
}

class Truck extends Vehicle {

    @Override
    void start() {
        System.out.println("Truck Started");
    }
}

/*
 * COMPILE-TIME ERROR
 *
 * Java does NOT support multiple inheritance of classes.
 *
 * Uncommenting the code below will produce a compilation error.
 */

// class HybridVehicle extends Car, Truck {
//
// }


/* ==========================================================
 * PART 2 : DIAMOND PROBLEM WITH INTERFACES
 * ==========================================================
 *
 *                Engine
 *                   \
 *                    \
 *                     SmartCar
 *                    /
 *                   /
 *        NavigationSystem
 *
 * Both interfaces provide a default implementation
 * of start().
 *
 * Java cannot decide which implementation should
 * be inherited by SmartCar.
 *
 * Therefore SmartCar MUST override start().
 *
 * ==========================================================
 */

interface Engine {

    default void startEngine() {
        System.out.println("Engine Start");
    }

    default void start() {
        System.out.println("Engine Default Start");
    }
}

interface NavigationSystem {

    default void start() {
        System.out.println("Navigation System Default Start");
    }
}

class SmartCar implements Engine, NavigationSystem {

    /*
     * Diamond Problem Resolution
     *
     * Both interfaces provide:
     *
     * default void start()
     *
     * Java forces us to override the method
     * and resolve the ambiguity.
     */

    @Override
    public void start() {

        System.out.println("SmartCar Starting");

        /*
         * Explicitly call both interface methods.
         */

        Engine.super.start();
        NavigationSystem.super.start();
    }

    void drive() {
        System.out.println("SmartCar Driving");
    }
}


/* ==========================================================
 * DRIVER CLASS
 * ==========================================================
 */

public class DiamondProblemDemo {

    public static void main(String[] args) {

        System.out.println(
                "========== CLASS DIAMOND PROBLEM =========="
        );

        Car car = new Car();
        Truck truck = new Truck();

        car.start();
        truck.start();

        /*
         * If Java allowed:
         *
         * HybridVehicle hv = new HybridVehicle();
         * hv.start();
         *
         * JVM would not know whether to call:
         *
         * Car.start()
         * OR
         * Truck.start()
         *
         * Therefore Java disallows:
         *
         * class HybridVehicle extends Car, Truck
         */

        System.out.println(
                "\n========== INTERFACE DIAMOND PROBLEM =========="
        );

        SmartCar smartCar = new SmartCar();

        smartCar.start();

        smartCar.startEngine();

        smartCar.drive();
    }
}