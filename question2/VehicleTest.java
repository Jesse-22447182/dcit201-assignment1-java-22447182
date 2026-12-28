public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.00, "Circle - Madina"),
            new Taxi("GW-4410-23", 8.00, true),
            new IntercityBus("AS-9021-22", 45, 30.00, "STC"),
            new VipBus("GT-7788-25", 40, 40.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.1f km: GHS %.2f%n%n", tripKm, v.calculateFare(tripKm));
        }
    }
}