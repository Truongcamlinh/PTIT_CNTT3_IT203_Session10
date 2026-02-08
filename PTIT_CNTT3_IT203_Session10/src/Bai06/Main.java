package Bai06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1500));
        products.add(new Product("Mouse", 20));
        products.add(new Product("Keyboard", 50));
        products.add(new Product("Monitor", 300));

        Collections.sort(products, new Comparator<Product>() {
            private boolean ascending = true;

            @Override
            public int compare(Product p1, Product p2) {
                if (ascending) {
                    return Double.compare(p1.getPrice(), p2.getPrice());
                } else {
                    return Double.compare(p2.getPrice(), p1.getPrice());
                }
            }
        });

        System.out.println("Danh sách sản phẩm theo giá tăng dần:");
        for (Product p : products) {
            System.out.println(p);
        }

        products.sort(
                (p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName())
        );

        System.out.println("\nDanh sách sản phẩm theo tên A-Z:");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
