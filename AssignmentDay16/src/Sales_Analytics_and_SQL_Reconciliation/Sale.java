package Sales_Analytics_and_SQL_Reconciliation;

import java.time.LocalDate;

public class Sale {
    private int orderId;
    private String customer;
    private String category;
    private String region;
    private String city;
    private LocalDate date;
    private int quantity;
    private Double price;

    public Sale(int orderId, String customer, String category,
                String region, String city, LocalDate date,
                int quantity, Double price) {
        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.region = region;
        this.city = city;
        this.date = date;
        this.quantity = quantity;
        this.price = price;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getCategory() {
        return category;
    }

    public String getRegion() {
        return region;
    }

    public String getCity() {
        return city;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    public double getRevenue() {
        return quantity * price;
    }
}
