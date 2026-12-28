package Retail_Inventory_Manager;

public class Supplier implements Identifiable{
    private String id;
    private String supplierName;
    private String location;

    public Supplier(String id, String supplierName, String location)
    {
        this.id = id;
        this.supplierName = supplierName;
        this.location = location;
    }
    @Override
    public String getId()
    {
        return id;
    }
    @Override
    public String toString()
    {
        return id + " " + supplierName + " " + location;
    }
}
