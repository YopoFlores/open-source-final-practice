package com.apuwinery.platform.u202412124;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Entry point of the APU Winery Terroir Shield RESTful API.
 * <p>
 * Enables JPA auditing so that {@code createdAt} and {@code updatedAt} are populated automatically.
 * </p>
 *
 * @author Juan Diego Flores Rios
 */
@SpringBootApplication
@EnableJpaAuditing
public class Eb7737u202412124Application {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Eb7737u202412124Application.class, args);
    }
}
