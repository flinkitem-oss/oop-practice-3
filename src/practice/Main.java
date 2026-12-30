package practice;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Rex", 3, "Labrador");
        System.out.println(dog.getName() + ", " + dog.getAge() + ", " + dog.getBreed());
        dog.eat();
        dog.sound();

        Driver driver = new Driver("Alex");
        Car car = new Car("Toyota", 150, driver);
        car.drive();

        Driver secondDriver = new Driver("Sam");
        car.setDriver(secondDriver);
        car.drive();
    }
}
