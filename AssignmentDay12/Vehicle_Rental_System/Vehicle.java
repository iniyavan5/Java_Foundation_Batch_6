package Vehicle_Rental_System;

abstract class Vehicle {
    private String registrationNumber;
    private VehicleType vehicleType;

    public Vehicle(String registrationNumber, VehicleType vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }
    public void setRegistrationNumber(String registrationNumber)
    {
        if(registrationNumber!=null && registrationNumber.matches("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}"))
        {
            this.registrationNumber=registrationNumber;
        }
        throw new IllegalArgumentException("Invalid RegistrationNumber");
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
    public double getDailyRate()
    {
        return vehicleType.getDailyRate();
    }
    public abstract double lateFee(int days);

}
