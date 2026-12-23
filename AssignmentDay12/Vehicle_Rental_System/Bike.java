package Vehicle_Rental_System;

public class Bike extends Vehicle implements Insurable{
    public Bike(String registrationNumber)
    {
        super(registrationNumber, VehicleType.BIKE);

    }
    @Override
    public double lateFee(int days)
    {
        return days * 200;
    }
    @Override
    public double calculateInsurance()
    {
        return 4000;
    }
}
