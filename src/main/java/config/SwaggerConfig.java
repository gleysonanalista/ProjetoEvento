package config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("API Cadastro de Eventos")
                        .version("1.0.0")
                        .description(
                                "Documentação da API de Cadastro de Eventos"
                        )
                        .contact(new Contact()
                                .name("Equipe de Desenvolvimento")
                                .email("suporte@empresa.com")));
    }
}
