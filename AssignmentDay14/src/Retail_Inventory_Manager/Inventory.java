package Retail_Inventory_Manager;

import java.util.HashMap;

public class Inventory {
    HashMap<String, Product> inventory = new HashMap<>();
    public void addProduct(Product product)
    {
        inventory.put(product.getId(), product);
    }
    public void updateProduct(String id, int capacity)
    {
        Product product = inventory.get(id);
        if (product != null)
        {
            product.setCapacity(capacity);
        }
        else
        {
            System.out.println("Product not found");
        }
    }
    public void removeProduct(String id)
    {
        if (inventory.containsKey(id))
        {
            inventory.remove(id);
        }
        else
        {
            System.out.println("Product not found");
        }
    }
    public void lowStock()
    {
        System.out.println("\nLow Stock Products:");
        for (Product product : inventory.values())
        {
            if (product.getCapacity() < 10)
            {
                System.out.println(product.getId() + " " +product.getProductName() + " " +product.getCapacity());
            }
        }
    }
    public void displayProducts()
    {
        System.out.println("\nAll Products:");
        for (Product product : inventory.values())
        {
            System.out.println(product.getId() + " " +product.getProductName() + " " +product.getCategory() + " " +product.getCapacity());
        }
    }
}
