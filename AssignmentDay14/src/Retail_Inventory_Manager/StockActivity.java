package Retail_Inventory_Manager;

public class StockActivity {
    private final String productName;
    private final int quantity;
    private final String movement;

    public StockActivity(String productName, int quantity, String movement)
    {
        this.productName = productName;
        this.quantity = quantity;
        this.movement = movement;
    }

    public String toString()
    {
        return productName + " " + movement + " " + quantity;
    }
}
