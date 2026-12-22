package com.calculator;

import java.util.Scanner;

public class UtilityBilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double units;
        double bill = 0;
        double fixedCharge = 0;
        double surcharge = 0;
        double rebate = 0;
        double total;
        System.out.println("UTILITY BILLING CALCULATOR");
        System.out.print("Enter consumer name: ");
        String name = sc.nextLine();
        System.out.print("Enter consumer category (domestic/commercial/industrial): ");
        String category = sc.nextLine().toLowerCase();
        System.out.print("Enter electricity units consumed: ");
        units = sc.nextDouble();

        if (units < 0)
        {
            System.out.println("Invalid units");
            return;
        }
        if (units <= 100)
        {
            bill = units * 2;
        }
        else if (units <= 200)
        {
            bill = (100 * 2) + (units - 100) * 3;
        }
        else if (units <= 400) 
        {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }
        else 
        {
            bill = (100 * 2) + (100 * 3) + (200 * 5)+ (units - 400) * 7;
        }
        switch (category) {

            case "domestic":
                fixedCharge = 50;
                break;

            case "commercial":
                fixedCharge = 150;
                break;

            case "industrial":
                fixedCharge = 300;
                break;
            default:
                fixedCharge = -1;
                break;
        }
        if (fixedCharge == -1) 
        {
            System.out.println("Invalid consumer category");
            return;
        }

        System.out.print("Payment method (online/offline): ");
        String payment = sc.next().toLowerCase();

        System.out.print("Is payment late? (yes/no): ");
        String late = sc.next().toLowerCase();

        if (late.equals("yes")) 
        {
            surcharge = bill * 0.05;
        }

        if (payment.equals("online"))
        {
            rebate = bill * 0.02;
        }
        total = bill + fixedCharge + surcharge - rebate;

        System.out.println("\nELECTRICITY BILL");
        System.out.println("Consumer Name : " + name);
        System.out.println("Category      : " + category);
        System.out.println("Units Used    : " + units);
        System.out.println("Energy Charge : Rs." + bill);
        System.out.println("Fixed Charge  : Rs." + fixedCharge);
        System.out.println("Surcharge     : Rs." + surcharge);
        System.out.println("Rebate        : Rs." + rebate);
        System.out.println("Total Bill    : Rs." + total);
        System.out.println("\n12 MONTH STATEMENT");

        for (int month = 1; month <= 12; month++) 
        {
            System.out.println("Month " + month + " : Rs." + total);
        }
        int reading;
        System.out.println("\nEnter meter readings (0 to stop)");
        do {
            System.out.print("Enter reading: ");
            reading = sc.nextInt();

            if (reading > 0) 
            {
                System.out.println("Meter reading saved: " + reading);
            }
            else if (reading < 0) 
            {
                System.out.println("Invalid reading");
            }

        } 
        while (reading != 0);
        System.out.println("\nPRIMITIVE CASTING");
        int a = 10;
        int b = 3;
        System.out.println("Integer division: " + (a / b));
        System.out.println("Correct division: " + ((double) a / b));
        int number = 2147483647;
        System.out.println("Overflow result: " + (number + 1));
        long correctNumber = 2147483647L + 1;
        System.out.println("Correct result: " + correctNumber);
        double amount = 250.75;
        int convertedAmount = (int) amount;
        System.out.println("Double value: " + amount);
        System.out.println("Converted int: " + convertedAmount);
        sc.close();
    }
}

