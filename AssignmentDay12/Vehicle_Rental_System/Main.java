package Vehicle_Rental_System;

public class Main {
    public static void main(String[] args)
    {
        Customer customer = new Customer("Arun", "C101");
        Car car = new Car("TN10AB1234");
        Rental rental = new Rental(car, customer, 3);
        Billing billing = new Billing();
        Printer printer = new Printer();
        printer.printRentalDetails(rental);
        double total = billing.calculateBill(rental, 2);
        System.out.println("Final Bill: " + total);
    }
}
