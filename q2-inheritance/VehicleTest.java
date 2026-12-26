// Name: Ayitey Joseph Nartey | Student ID:22475425| Question: 2

public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] vehicles ={
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
                new Taxi("GT-5678-23", 5.00, true),
                new IntercityBus("AS-9012-22", 50, 20.00, "STC"),
                new VipBus("GW-3456-25", 35, 20.00, "VIP Jeoun", true)
        };
    for (Vehicle v : vehicles){
        System.out.println(v.getDetails());
        System.out.println("Fare for 20km: GHS " + String.format("%.2f", v.calculateFare(20)));
    }

    }
}

