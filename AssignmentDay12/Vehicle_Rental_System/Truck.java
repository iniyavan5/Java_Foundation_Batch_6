package Vehicle_Rental_System;

public class Truck extends Vehicle implements Insurable
{

        public Truck(String registrationNumber)
        {
            super(registrationNumber, VehicleType.TRUCK);
        }
        @Override
        public double lateFee(int days) {

            return days * 800;
        }
        @Override
        public double calculateInsurance()
        {
               return 5000;
        }
}

