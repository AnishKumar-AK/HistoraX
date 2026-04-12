package com.museum.config;

import com.museum.repository.ArtifactRepository;
import com.museum.repository.KnowledgeTripleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
        @Bean
        public CommandLineRunner seedData(ArtifactRepository artifactRepo, KnowledgeTripleRepository tripleRepo) {
                return args -> {
                        if (artifactRepo.count() > 0) {
                                System.out.println("Data already exists. Skipping Data Seeder.");
                                return;
                        }

                        System.out.println("DATA SEEDER COMPLETE. ARTIFACTS IN DB: " + artifactRepo.count());
                };
        }
}
