package w4;

public class Test {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Car(), new Bike(), new ElectricCar() };
        for (Vehicle vehicle : vehicles) {
            System.out.print("Vehicle type: " + vehicle.getType() + ". Max speed: " + vehicle.getMaxSpeed());
            if (vehicle.getType().equals("ElectricCar")) {
                ElectricCar ec = (ElectricCar) vehicle;
                System.out.print(". Battery level before charging: " + ec.getBatteryLevel());
                ec.chargeBattery();
                System.out.print(". Battery level after charging: " + ec.getBatteryLevel());
            }
            System.out.println();
        }
    }    
}
