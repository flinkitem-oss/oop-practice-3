package practice;

public class Car {
    private String brand;
    private final Engine engine;
    private Driver driver;

    public Car(String brand, int power, Driver driver) {
        this.brand = brand;
        this.engine = new Engine(power);
        this.driver = driver;
    }

    public String getBrand() {
        return brand;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void drive() {
        engine.start();
        System.out.println(brand + ": " + engine.getPower() + " hp");
        System.out.println(driver.getName() + " is driving");
    }
}
