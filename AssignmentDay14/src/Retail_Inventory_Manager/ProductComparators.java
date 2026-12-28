package Retail_Inventory_Manager;

import java.util.Comparator;

public class ProductComparators {
    public static Comparator<Product> stockDescending = new Comparator<Product>()
    {
        @Override
        public int compare(Product p1, Product p2)
        {
            return Integer.compare(p2.getCapacity(), p1.getCapacity());
        }
    };
    public static Comparator<Product> nameSorting = new Comparator<Product>()
    {
        @Override
        public int compare(Product p1, Product p2)
        {
            return p1.getProductName().compareTo(p2.getProductName());
        }
    };
}
