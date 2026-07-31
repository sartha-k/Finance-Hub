package com.examly.springapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
public OpenAPI customOpenAPI() {
    return new OpenAPI()
            .info(new Info()
                    .title("Finance Hub Management API")
                    .version("1.0")
                    .description("""
                            Developed by Team Jakarta Hi-Jackers

                            Team Members:
                            • Ayush
                            • Himani
                            • Gautam
                            • Sarthak
                            • Suryansh
                            • Rizak
                            """)
                    .contact(new Contact()
                            .name("Team Jakarta Hi-Jackers")));
}
}