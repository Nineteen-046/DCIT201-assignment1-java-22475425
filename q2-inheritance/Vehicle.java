// Name: Ayitey Joseph Nartey | Student ID: 22475425 | Question:

public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double basefare){
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = basefare;
    }

    public final String getRegistrationNumber(){
        return registrationNumber;
    }
    public int getCapacity(){
        return capacity;
    }
    public double calculateFare(double km){
        return baseFare + RATE_PER_KM * km;
    }
    public String getDetails(){
        return "Reg" + registrationNumber + "| Capacity: " + capacity;
    }
}
