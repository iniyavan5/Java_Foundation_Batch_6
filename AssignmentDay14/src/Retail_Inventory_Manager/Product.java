package Retail_Inventory_Manager;

public class Product implements Comparable<Product>,Identifiable{
    private String id;
    private String productName;
    private String category;
    private int capacity;

    public Product(String id, String productName, String category, int capacity) {
        this.id = id;
        this.productName = productName;
        this.category = category;
        this.capacity = capacity;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public int getCapacity() {
        return capacity;
    }
    @Override
    public int compareTo(Product p)
    {
        return this.category.compareTo(p.category);
    }
}
