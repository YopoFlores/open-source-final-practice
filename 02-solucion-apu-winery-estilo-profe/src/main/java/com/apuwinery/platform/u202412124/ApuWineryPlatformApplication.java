package com.apuwinery.platform.u202412124;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class for the APU Winery Terroir Shield Platform application.
 *
 * <p>Initializes Spring Boot auto-configuration and JPA auditing infrastructure.</p>
 *
 * @author Juan Diego Flores Rios
 */
@EnableJpaAuditing
@SpringBootApplication
public class ApuWineryPlatformApplication {

    /**
     * Application entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ApuWineryPlatformApplication.class, args);
    }

}
