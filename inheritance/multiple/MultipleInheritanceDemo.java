package inheritance.multiple;

interface Engine {

    void startEngine();
}

interface EntertainmentSystem {

    void playMusic();
}

class Car implements Engine, EntertainmentSystem {

    @Override
    public void startEngine() {
        System.out.println("Engine Started");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing Music");
    }

    void drive() {
        System.out.println("Car Driving");
    }
}

public class MultipleInheritanceDemo {

    public static void main(String[] args) {

        Car car = new Car();

        car.startEngine();
        car.playMusic();
        car.drive();
    }
}