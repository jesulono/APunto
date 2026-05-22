package com.latintech.apunto.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = "com.latintech.apunto.repositories.mongo" // Aisla los repositorios de Mongo
)
public class MongoConfig {
    // Spring Boot autoconfigura el MongoClient basándose en spring.data.mongodb.uri
}