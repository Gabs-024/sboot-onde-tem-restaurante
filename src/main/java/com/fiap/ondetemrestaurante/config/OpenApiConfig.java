package com.fiap.ondetemrestaurante.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("Onde Tem Restaurante API")
                .description("Gestão de usuários de uma rede de restaurantes")
                .version("v1"));
    }
}