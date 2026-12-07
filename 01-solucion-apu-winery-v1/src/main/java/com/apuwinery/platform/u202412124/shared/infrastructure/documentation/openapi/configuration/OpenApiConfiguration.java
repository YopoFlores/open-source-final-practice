package com.apuwinery.platform.u202412124.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI general documentation of the APU Winery Terroir Shield RESTful API.
 *
 * @author Juan Diego Flores Rios
 */
@Configuration
public class OpenApiConfiguration {

    /**
     * Builds the general OpenAPI information.
     *
     * @return the OpenAPI definition
     */
    @Bean
    public OpenAPI apuWineryPlatformOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("APU Winery Terroir Shield API")
                        .description("RESTful API for fermentation monitoring of wine batches and priority "
                                + "allocation of wine orders to high-end restaurants.")
                        .version("v1.0.0")
                        .license(new License().name("Apache 2.0").url("https://springdoc.org")))
                .externalDocs(new ExternalDocumentation()
                        .description("APU Winery")
                        .url("https://www.apuwinery.com/"));
    }
}
