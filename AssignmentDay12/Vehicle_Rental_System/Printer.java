package Vehicle_Rental_System;

public class Printer {
    public void printRentalDetails(Rental rental) {

        System.out.println("Customer Name: " +rental.getCustomer().getCustomerName());
        System.out.println("Customer ID: " +rental.getCustomer().getCustomerId());
        System.out.println("Vehicle Type: " +rental.getVehicle().getVehicleType());
        System.out.println("Registration Number: " +rental.getVehicle().getRegistrationNumber());
        System.out.println("Rental Days: " +rental.getDays());
        System.out.println("Rental Amount: " +rental.calculateRentalAmount());
    }
}
