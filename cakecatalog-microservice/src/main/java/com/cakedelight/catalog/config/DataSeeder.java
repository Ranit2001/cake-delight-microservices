package com.cakedelight.catalog.config;

import com.cakedelight.catalog.models.Cake;
import com.cakedelight.catalog.repositories.CakeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(CakeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        new Cake("Chocolate Truffle", "Rich dark chocolate cake", "Chocolate", 25.99, true, "https://images.unsplash.com/photo-1578985545062-69928b1d9587"),
                        new Cake("Red Velvet", "Classic red velvet with cream cheese", "Velvet", 29.99, true, "https://images.unsplash.com/photo-1586788680404-3282a0270140"),
                        new Cake("Black Forest", "Traditional cherry and cream sponge cake", "Fruit", 22.50, true, "https://images.unsplash.com/photo-1606890737304-57a1ca8a5b62")
                ));
                System.out.println("Sample MySQL cake data seeded with image URLs!");
            }
        };
    }
}
