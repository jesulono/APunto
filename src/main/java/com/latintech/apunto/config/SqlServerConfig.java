package com.latintech.apunto.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.latintech.apunto.repositores.sql" // ¡Muy importante! Solo busca repositorios SQL aquí
)
@EntityScan(basePackages = "com.latintech.apunto.domain.sql") // Solo escanea entidades JPA aquí
public class SqlServerConfig {
    // No necesitas instanciar el DataSource manualmente si usas spring.datasource en el .yml
}