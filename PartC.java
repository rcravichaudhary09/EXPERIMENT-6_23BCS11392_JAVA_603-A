package Package;

import java.util.*;
// import java.util.stream.*;
import static java.util.stream.Collectors.*;

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " | $" + price + " | " + category;
    }
}

public class PartC {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 12000, "Electronics"),
            new Product("Phone", 8000, "Electronics"),
            new Product("Shirt", 500, "Clothing"),
            new Product("Jeans", 800, "Clothing"),
            new Product("Watch", 2000, "Accessories")
        );

        
        Map<String, List<Product>> grouped = products.stream()
            .collect(groupingBy(p -> p.category));
        System.out.println("Products grouped by category:");
        grouped.forEach((category, list) -> {
            System.out.println(category + ": " + list);
        });

        
        Map<String, Optional<Product>> mostExpensive = products.stream()
            .collect(groupingBy(
                p -> p.category,
                maxBy(Comparator.comparingDouble(p -> p.price))
            ));
        System.out.println("\nMost expensive products by category:");
        mostExpensive.forEach((category, prod) -> {
            System.out.println(category + ": " + prod.get());
        });

        
        double avgPrice = products.stream()
            .collect(averagingDouble(p -> p.price));
        System.out.println("\nAverage price of all products: $" + avgPrice);
    }
}
