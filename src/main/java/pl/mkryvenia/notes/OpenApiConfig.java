package pl.mkryvenia.notes;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI notesOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Notes API")
                .description("Simple CRUD for notes (Java 17, Spring Boot, JPA, Flyway, PostgreSQL)")
                .version("1.0.0")
                .contact(new Contact().name("Mikita Kryvenia").email("nikita.krivenia@gmail.com")));
    }
}
