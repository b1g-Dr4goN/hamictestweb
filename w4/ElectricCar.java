package w4;

public class ElectricCar implements ElectricVehicle {
    private int batteryLevel;

    public ElectricCar() {
        this.batteryLevel = 50;
    }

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
        return 200;
    }

    @Override
    public String getType() {
        return "ElectricCar";
    }

    @Override
    public void chargeBattery() {
        this.batteryLevel = 100;
    }

    @Override
    public int getBatteryLevel() {
        return this.batteryLevel;
    }

}
