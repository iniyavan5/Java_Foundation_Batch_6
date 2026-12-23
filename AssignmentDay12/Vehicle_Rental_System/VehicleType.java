package Vehicle_Rental_System;

import java.security.PrivateKey;

public enum VehicleType {
    CAR(1000),
    BIKE(500),
    TRUCK(2000);
    private double  dailyRate;
    VehicleType(double dailyRate)
    {
        this.dailyRate=dailyRate;
    }

    public double getDailyRate() {
        return dailyRate;
    }
}
