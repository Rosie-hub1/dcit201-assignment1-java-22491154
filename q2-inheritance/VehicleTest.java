// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 2-Inheritance

public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Madina to Circle"),
                new Taxi("GW-2345-25", 10.00, true),
                new IntercityBus("GT-3456-26", 50, 20.00, "STC"),
                new VipBus("GV-4567-26", 40, 30.00, "VIP Jeoun", true)
        };
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: GHS " + vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}
