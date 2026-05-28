package upiicsa.dev.serviciovendedor.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Servicio Asesor de Ventas")
                .version("1.0.0")
                .description("API REST para el gestión de ventas en el sistema SIGCAO")
                .contact(new Contact()
                    .name("UPIICSA - Equipo de Desarrollo")
                    .email("desarrollo@sigcao.mx"))
                .license(new License()
                    .name("Apache 2.0"))
            );
    }
}
