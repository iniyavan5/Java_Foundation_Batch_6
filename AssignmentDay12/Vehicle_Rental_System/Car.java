package Vehicle_Rental_System;

public class Car extends Vehicle implements Insurable{
    public Car(String registrationNumber) {
        super(registrationNumber, VehicleType.CAR);
    }
    @Override
    public double lateFee(int days) {

        return days * 500;

    }
    @Override
    public double calculateInsurance()
    {
        return 1000;
    }
}
