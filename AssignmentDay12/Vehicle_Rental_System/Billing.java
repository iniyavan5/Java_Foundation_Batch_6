package Vehicle_Rental_System;

public class Billing {
    public double calculateBill(Rental rental, int lateDays) {

        double rentalAmount = rental.calculateRentalAmount();
        double lateAmount = rental.getVehicle().lateFee(lateDays);
        return rentalAmount + lateAmount;
    }
}
