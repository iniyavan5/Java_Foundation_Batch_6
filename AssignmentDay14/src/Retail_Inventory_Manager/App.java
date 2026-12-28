
package Retail_Inventory_Manager;

import java.util.ArrayList;
import java.util.Collections;

public class App {

    public static void main(String[] args) {

        System.out.println("Task 1");
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product("P101", "Laptop", "Electronics", 20));
        inventory.addProduct(new Product("P102", "Mouse", "Electronics", 5));
        inventory.addProduct(new Product("P103", "Chair", "Furniture", 15));
        inventory.addProduct(new Product("P104", "Table", "Furniture", 3));
        inventory.displayProducts();
        inventory.updateProduct("P101", 30);
        inventory.removeProduct("P103");
        System.out.println("Low Stock Products:");
        inventory.lowStock();
        System.out.println("\nTask 2");
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("P101", "Laptop", "Electronics", 20));
        products.add(new Product("P102", "Mouse", "Electronics", 5));
        products.add(new Product("P103", "Chair", "Furniture", 15));
        products.add(new Product("P104", "Table", "Furniture", 3));
        System.out.println("Sort by Category:");
        Collections.sort(products);
        for (Product p : products)
        {
            System.out.println(p.getProductName() + " " + p.getCategory());
        }
        System.out.println("Sort by Stock:");
        Collections.sort(products, ProductComparators.stockDescending);
        for (Product p : products)
        {
            System.out.println(p.getProductName() + " " + p.getCapacity());
        }
        System.out.println("Sort by Name:");
        Collections.sort(products, ProductComparators.nameSorting);
        for (Product p : products)
        {
            System.out.println(p.getProductName());
        }
        System.out.println("\nTask 3");
        ActivityLog log = new ActivityLog();
        log.addActivity(new StockActivity("Laptop", 10, "Added"));
        log.addActivity(new StockActivity("Mouse", 5, "Removed"));
        log.addActivity(new StockActivity("Chair", 8, "Added"));
        log.addActivity(new StockActivity("Table", 2, "Removed"));
        log.displayActivities();
        System.out.println("\nTask 4");
        Repository<Product> productRepo = new Repository<>();
        productRepo.add(new Product("P201", "Keyboard", "Electronics", 12));
        productRepo.add(new Product("P202", "Monitor", "Electronics", 8));
        productRepo.display();

        Product p = productRepo.findById("P201");
        if (p != null)
        {
            System.out.println("Found Product: " + p.getProductName());
        }
        Repository<Supplier> supplierRepo = new Repository<>();
        supplierRepo.add(new Supplier("S101", "ABC Suppliers", "Chennai"));
        supplierRepo.add(new Supplier("S102", "XYZ Traders", "Bangalore"));
        supplierRepo.display();
        supplierRepo.remove("S101");
        System.out.println("After Removing Supplier:");
        supplierRepo.display();

        System.out.println("\nTask 5");

        int a = 100;
        Integer b = a;
        System.out.println("Autoboxing: " + b);
        Integer x = 200;
        int y = x;
        System.out.println("Unboxing: " + y);
        Integer num1 = 100;
        Integer num2 = 100;
        System.out.println("Integer Cache: " + (num1 == num2));
        Integer num3 = 200;
        Integer num4 = 200;
        System.out.println("Outside Cache: " + (num3 == num4));
        System.out.println("Using equals(): " + num3.equals(num4));

    }
}
