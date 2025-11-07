package com.proyecto.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI api() {
        return new OpenAPI()
                .info(new Info().title("Plataforma Educativa API").version("v1").description("API REST"))
                .externalDocs(new ExternalDocumentation().description("Docs").url("/swagger-ui.html"));
    }
}

