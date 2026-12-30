package practice;

public class Engine {
    private int power;

    public Engine(int power) {
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    public void start() {
        System.out.println("Engine started");
    }
}
