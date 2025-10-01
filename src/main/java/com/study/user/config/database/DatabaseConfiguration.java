package com.study.user.config.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class DatabaseConfiguration { // Configuration to database connection

    @Value("${spring.datasource.url}") // To get values from application.yml
    String url;

    @Value("${spring.datasource.username}")
    String username;

    @Value("${spring.datasource.password}")
    String password;

    @Value("${spring.datasource.jdbc-class-name}")
    String driver;

    @Bean
    public HikariDataSource hikariDataSource(){ // To define datasource into Spring configuration

        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(this.url);
        hikariConfig.setUsername(this.username);
        hikariConfig.setPassword(this.password);
        hikariConfig.setDriverClassName(this.driver);

        hikariConfig.setMaximumPoolSize(10); // Maximum connection
        hikariConfig.setMinimumIdle(1); // Size initial pool
        hikariConfig.setPoolName("user_study-db-pool");
        hikariConfig.setMaxLifetime(600000); // Lifetime of connection = 10m by ms
        hikariConfig.setConnectionTimeout(100000); // Time out to get a connection
        hikariConfig.setConnectionTestQuery("select 1"); // Test connection

        return new HikariDataSource(hikariConfig);
    }

}
