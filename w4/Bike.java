package w4;

public class Bike implements Vehicle {
    public Bike() {}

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
        return 80;
    }

    @Override
    public String getType() {
        return "Bike";
    }
}
