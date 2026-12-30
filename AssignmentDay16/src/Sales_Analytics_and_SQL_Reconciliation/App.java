package Sales_Analytics_and_SQL_Reconciliation;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {
    static class DataQualityException extends RuntimeException {
        public DataQualityException(String message) {
            super(message);
        }
    }
    public static void main(String[] args) {

        List<Sale> sales = Arrays.asList(
                new Sale(101, "Arun", "Electronics", "South", "Chennai",
                        LocalDate.of(2026, 1, 10), 2, 25000.0),
                new Sale(102, "Bala", "Furniture", "South", "Coimbatore",
                        LocalDate.of(2026, 1, 15), 1, 15000.0),
                new Sale(103, "Arun", "Electronics", "South", "Chennai",
                        LocalDate.of(2026, 2, 5), 1, 30000.0),
                new Sale(104, "Divya", "Clothing", "North", "Delhi",
                        LocalDate.of(2026, 2, 12), 5, 500.0),
                new Sale(105, "Bala", "Furniture", "South", "Madurai",
                        LocalDate.of(2026, 2, 20), 2, 10000.0),
                new Sale(106, "Kumar", "Clothing", "West", "Mumbai",
                        LocalDate.of(2026, 3, 5), 3, 800.0),
                new Sale(107, "Divya", "Electronics", "North", "Delhi",
                        LocalDate.of(2026, 3, 10), 1, 20000.0),
                new Sale(108, "Arun", "Furniture", "South", "Chennai",
                        LocalDate.of(2026, 3, 15), 1, 12000.0),
                new Sale(109, "Kumar", "Clothing", "West", "Pune",
                        LocalDate.of(2026, 3, 20), 2, 600.0),
                new Sale(110, "Ravi", "Electronics", "East", "Kolkata",
                        LocalDate.of(2026, 3, 25), 1, null)
        );
        List<Sale> validSales = new ArrayList<>();

        System.out.println("\nTask 3");
        for (Sale sale : sales)
        {
            try {
                if (sale.getPrice() == null)
                {
                    throw new DataQualityException("Missing price for Order ID: " + sale.getOrderId());
                }
                validSales.add(sale);
            }
            catch (DataQualityException e)
            {
                System.out.println(e.getMessage());
                System.out.println("Skipping invalid record.");
            }
        }
        System.out.println("Valid records: " + validSales.size());

        System.out.println("\nTask 1");
        Map<String, Double> categoryRevenue =validSales.stream()
                        .collect(Collectors.groupingBy(
                                Sale::getCategory,
                                Collectors.summingDouble(Sale::getRevenue)
                        ));

        categoryRevenue.forEach((category, revenue) ->
                System.out.println(category + " : " + revenue)
        );
        Map<String, Double> customerRevenue =validSales.stream()
                        .collect(Collectors.toMap(Sale::getCustomer,Sale::getRevenue,Double::sum));
        customerRevenue.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(entry ->
                        System.out.println(entry.getKey() + " : " + entry.getValue())
                );
        Map<Boolean, List<Sale>> partitionedSales =validSales.stream()
                        .collect(Collectors.partitioningBy(sale -> sale.getRevenue() >= 10000));
        partitionedSales.get(true).forEach(sale ->
                System.out.println(sale.getOrderId() + " : " + sale.getRevenue())
        );
        partitionedSales.get(false).forEach(sale ->
                System.out.println(sale.getOrderId() + " : " + sale.getRevenue())
        );
        Map<YearMonth, Double> monthlySales =validSales.stream()
                        .collect(Collectors.groupingBy(
                                sale -> YearMonth.from(sale.getDate()),
                                Collectors.summingDouble(Sale::getRevenue)));
        monthlySales.forEach((month, revenue) ->
                System.out.println(month + " : " + revenue));
        Map<String, Long> customerOrders =validSales.stream()
                        .collect(Collectors.groupingBy(
                                Sale::getCustomer,
                                Collectors.counting()
                        ));
        customerOrders.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry ->
                        System.out.println(entry.getKey() + " : " + entry.getValue())
                );
        double averageBasket =validSales.stream()
                        .mapToDouble(Sale::getRevenue)
                        .average()
                        .orElse(0.0);

        System.out.println(averageBasket);

        System.out.println("\nTask 2 - Multi-level Grouping");
        Map<String, Map<String, Long>> regionCityOrders =validSales.stream()
                        .collect(Collectors.groupingBy(
                                Sale::getRegion,
                                Collectors.groupingBy(
                                        Sale::getCity,
                                        Collectors.counting()
                                )
                        ));

        regionCityOrders.forEach((region, cities) -> {
            System.out.println(region);
            cities.forEach((city, count) ->
                    System.out.println("  " + city + " : " + count)
            );
        });
        }
}
