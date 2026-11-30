package com.coworkhub.config;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class CargadorDatosExamen implements CommandLineRunner {

    private final DataSource dataSource;

    public CargadorDatosExamen(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {
        new ResourceDatabasePopulator(
                new ClassPathResource("import.sql")
        ).execute(dataSource);
    }
}
