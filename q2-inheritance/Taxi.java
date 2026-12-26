// Name: Ayitey Joseph Nartey | Student ID: 22475425 | Question:

public class Taxi extends Vehicle{
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }
    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if (airConditioned){
            fare = fare * 1.20;
        }
        return fare;
    }
    @Override
    public String getDetails(){
        return super.getDetails() + "| A/C: " + (airConditioned ? "Yes" : "No");
    }

}
