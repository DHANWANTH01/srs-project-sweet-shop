package com.iamneo.ssims.config;

import com.iamneo.ssims.model.*;
import com.iamneo.ssims.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner initDatabase(
            CategoryRepository categoryRepository,
            ProductRepository productRepository,
            WarehouseRepository warehouseRepository,
            UserRepository userRepository,
            StockEntryRepository stockEntryRepository,
            StockMovementRepository stockMovementRepository) {
        return args -> {
            // Seed only if categories are empty to avoid wiping user data
            if (categoryRepository.count() == 0) {
                System.out.println("Seeding initial data...");

                // Seed Categories
                Category milkSweets = new Category(null, "Milk Sweets", "https://images.unsplash.com/photo-1589119908995-c6837fa14848?q=80&w=400&auto=format");
                Category dryFruits = new Category(null, "Dry Fruit Sweets", "https://images.unsplash.com/photo-1596591606975-97ee5cef3a1e?q=80&w=400&auto=format");
                Category bengaliSweets = new Category(null, "Bengali Sweets", "https://images.unsplash.com/photo-1626132646529-5003375a954e?q=80&w=400&auto=format");
                Category savories = new Category(null, "Savories", "https://images.unsplash.com/photo-1605197509751-62ad29700318?q=80&w=400&auto=format");
                categoryRepository.saveAll(Arrays.asList(milkSweets, dryFruits, bengaliSweets, savories));

                // Seed Warehouses
                Warehouse kitchen = new Warehouse(null, "Main Kitchen", "Floor 1", "https://images.unsplash.com/photo-1556910103-1c02745aae4d?q=80&w=400&auto=format");
                Warehouse coldStore = new Warehouse(null, "Cold Storage", "Floor 1, Zone A", "https://images.unsplash.com/photo-1586528116311-ad866a7b1023?q=80&w=400&auto=format");
                Warehouse counter = new Warehouse(null, "Display Counter 1", "Ground Floor", "https://images.unsplash.com/photo-1534422298391-e4f8c170db06?q=80&w=400&auto=format");
                warehouseRepository.saveAll(Arrays.asList(kitchen, coldStore, counter));

                // Seed Products
                Product p1 = productRepository.save(new Product(null, "Rasgulla", "Soft cheese balls in syrup", "/images/rasgulla.png", bengaliSweets));
                Product p2 = productRepository.save(new Product(null, "Kaju Katli", "Premium cashew fudge", "/images/kaju_katli.png", dryFruits));
                Product p3 = productRepository.save(new Product(null, "Milk Peda", "Traditional thickened milk fudge", "/images/milk_peda.png", milkSweets));
                Product p4 = productRepository.save(new Product(null, "Gulab Jamun", "Fried milk mawa balls in sugar syrup", "https://images.unsplash.com/photo-1589119908995-c6837fa14848?q=80&w=1000&auto=format&fit=crop", bengaliSweets));
                Product p5 = productRepository.save(new Product(null, "Motichoor Ladoo", "Fine gram flour pearls in ghee", "https://images.unsplash.com/photo-1605197509751-62ad29700318?q=80&w=1000&auto=format&fit=crop", milkSweets));
                Product p6 = productRepository.save(new Product(null, "Bikaneri Bhujia", "Crispy savory gram flour snack", "https://images.unsplash.com/photo-1626132646529-5003375a954e?q=80&w=1000&auto=format&fit=crop", savories));
                Product p7 = productRepository.save(new Product(null, "Dry Fruit Mix", "Assorted nuts and dried fruits", "https://images.unsplash.com/photo-1596591606975-97ee5cef3a1e?q=80&w=1000&auto=format&fit=crop", dryFruits));

                // Seed Stock Entries (Current inventory levels)
                stockEntryRepository.save(new StockEntry(null, 50, p1, kitchen));
                stockEntryRepository.save(new StockEntry(null, 25, p1, coldStore));
                stockEntryRepository.save(new StockEntry(null, 15, p1, counter));
                
                stockEntryRepository.save(new StockEntry(null, 100, p2, counter));
                stockEntryRepository.save(new StockEntry(null, 40, p2, coldStore));
                
                stockEntryRepository.save(new StockEntry(null, 8, p3, counter)); // Low stock alert! (<10)
                
                stockEntryRepository.save(new StockEntry(null, 60, p4, coldStore));
                stockEntryRepository.save(new StockEntry(null, 20, p4, counter));
                
                stockEntryRepository.save(new StockEntry(null, 120, p6, kitchen));
                stockEntryRepository.save(new StockEntry(null, 45, p6, counter));

                // Seed Stock Movements (History)
                stockMovementRepository.save(new StockMovement(null, 100, "IN", p1, kitchen));
                stockMovementRepository.save(new StockMovement(null, 25, "OUT", p1, kitchen));
                stockMovementRepository.save(new StockMovement(null, 25, "IN", p1, coldStore));
                
                stockMovementRepository.save(new StockMovement(null, 150, "IN", p2, counter));
                stockMovementRepository.save(new StockMovement(null, 50, "OUT", p2, counter));
                
                stockMovementRepository.save(new StockMovement(null, 20, "IN", p3, counter));
                stockMovementRepository.save(new StockMovement(null, 12, "OUT", p3, counter));
                
                stockMovementRepository.save(new StockMovement(null, 80, "IN", p4, coldStore));
                stockMovementRepository.save(new StockMovement(null, 20, "OUT", p4, coldStore));
                
                stockMovementRepository.save(new StockMovement(null, 200, "IN", p6, kitchen));
                stockMovementRepository.save(new StockMovement(null, 80, "OUT", p6, kitchen));

                System.out.println("Database seeding complete.");
            }

            if (userRepository.count() == 0) {
                userRepository.save(new User(null, "admin", "admin123", "ADMIN"));
                userRepository.save(new User(null, "user", "user123", "USER"));
                System.out.println("User data seeded.");
            }
        };
    }
}
