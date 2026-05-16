package uz.mimsoft.menu.service.product;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.reactive.config.EnableWebFlux;

@EnableWebFlux
@SpringBootApplication
@ConfigurationPropertiesScan
@ComponentScan("uz.mimsoft.menu.service")
@OpenAPIDefinition(
    info =
        @Info(
            title = "MENU Product Service v1.0",
            version = "1.0",
            description = "MENU Product Service v1.0 Documentation"),
    security = {@SecurityRequirement(name = "bearerAuth")},
    servers = {
      @Server(url = "https://api2-dev.lamenu.uz/", description = "Default Server URL"),
      @Server(url = "http://localhost:8004/", description = "Local Server URL"),
      @Server(url = "http://localhost:8014/", description = "Dev Server URL")
    })
@SecurityScheme(
    name = "bearerAuth",
    description = "JWT auth description",
    scheme = "bearer",
    type = SecuritySchemeType.HTTP,
    bearerFormat = "JWT",
    in = SecuritySchemeIn.HEADER)
public class ProductApplication {

  public static void main(final String[] args) {
    SpringApplication.run(ProductApplication.class, args);
  }
}
