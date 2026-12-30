package practice;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();

        Driver driver = new Driver("Alex");
        Car car = new Car(driver);
        car.drive();
    }
}


class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}


class Engine {
    public void start() {
        System.out.println("Engine started");
    }
}


class Driver {
    private String name;

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Car {
    private final Engine engine = new Engine();
    private Driver driver;

    public Car(Driver driver) {
        this.driver = driver;
    }

    public void drive() {
        engine.start();
        System.out.println(driver.getName() + " is driving");
    }
}
