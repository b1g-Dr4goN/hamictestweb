package w4;

public class Car implements Vehicle {
    public Car() {}

    @Override
    public void start() {
        System.out.println("Starting the engine...");
    }
    
    @Override
    public void stop() {
        System.out.println("Stopping the engine...");
    }

    @Override
    public int getMaxSpeed() {
        return 180;
    }

    @Override
    public String getType() {
        return "Car";
    }
}
