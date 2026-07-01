package com.example.productmanagement.repository;

import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

    private static final List<Product> database = new ArrayList<>();
    private static Integer idCounter = 5;

    static {
        database.add(new Product(1, "Laptop", "High performance laptop", 1200.00, 15));
        database.add(new Product(2, "Mouse", "Wireless mouse", 25.00, 100));
        database.add(new Product(3, "Keyboard", "Mechanical keyboard", 95.00, 50));
        database.add(new Product(4, "Monitor", "27 inch 4K monitor", 400.00, 8));
        database.add(new Product(5, "Headphones", "Noise-cancelling headphones", 150.00, 25));
    }

    public List<Product> findAll() {
        return new ArrayList<>(database);
    }

    public Optional<Product> findById(Integer id) {
        return database.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(++idCounter);
            product.setCreatedAt(LocalDateTime.now());
            product.setUpdatedAt(LocalDateTime.now());
            database.add(product);
        } else {
            database.stream()
                    .filter(p -> p.getId().equals(product.getId()))
                    .findFirst()
                    .ifPresent(p -> {
                        p.setName(product.getName());
                        p.setDescription(product.getDescription());
                        p.setPrice(product.getPrice());
                        p.setQuantity(product.getQuantity());
                        p.setUpdatedAt(LocalDateTime.now());
                    });
        }
        return product;
    }

    public void deleteById(Integer id) {
        database.removeIf(product -> product.getId().equals(id));
    }

    public List<Product> findByNameContainingIgnoreCase(String name) {
        return database.stream()
                .filter(product -> product.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> findByPriceBetween(Double minPrice, Double maxPrice) {
        return database.stream()
                .filter(product -> product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
}
