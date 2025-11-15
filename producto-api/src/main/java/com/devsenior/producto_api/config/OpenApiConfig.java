package com.devsenior.producto_api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.*;
import io.swagger.v3.oas.annotations.security.OAuthFlows;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.*;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(info = @Info(title = "API de Productos DEVSENIOR", description = "Conjunto de servicios destinados a realizar operaciones basicas sobre productos", version = "v1"), servers = {
        @Server(url = "${server.servlet.context-path}", description = "Generate server url")
})
@SecurityScheme(name = "client-credentials", type = SecuritySchemeType.OAUTH2, flows = @OAuthFlows(clientCredentials = @OAuthFlow(tokenUrl = "${spring.oAuthFlow.tokenUrl}")))
@Configuration
public class OpenApiConfig {
}