package com.seated.mvp;

import com.seated.mvp.domain.*;
import com.seated.mvp.repo.TableRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import java.time.Instant;

@Component
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(TableRepository repo) {
        return args -> {
            // Only create tables if the database is empty
            if (repo.count() == 0) {
                repo.save(new RestaurantTable(1, 4, TableState.READY, null, Instant.now()));
                repo.save(new RestaurantTable(2, 2, TableState.READY, null, Instant.now()));
                repo.save(new RestaurantTable(3, 4, TableState.READY, null, Instant.now()));
                repo.save(new RestaurantTable(4, 6, TableState.READY, null, Instant.now()));
                repo.save(new RestaurantTable(5, 4, TableState.READY, null, Instant.now()));
                repo.save(new RestaurantTable(6, 8, TableState.READY, null, Instant.now()));
                System.out.println("--- TABLES CREATED ---");
            }
        };
    }
}