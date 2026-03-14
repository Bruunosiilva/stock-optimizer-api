package com.bruunosiilva.stockoptimizer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Stock Optimizer API")
                        .description("API REST para monitoramento e otimização de estoque — redução de capital parado")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Bruno Silva")
                                .url("https://github.com/bruunosiilva")));
    }
}