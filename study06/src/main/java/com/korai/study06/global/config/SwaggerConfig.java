package com.korai.study06.global.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.Security;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        String jwtSchemeName = "bearerAuth";
        SecurityRequirement securityRequirement = new SecurityRequirement().addList(jwtSchemeName);

        SecurityScheme securityScheme = new SecurityScheme();
        securityScheme
                .name(jwtSchemeName)
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")       //자동으로 붙는거임, openapi 가능임
                .bearerFormat("JWT");

        Components components = new Components();
        components.addSecuritySchemes(jwtSchemeName, new SecurityScheme());

        Info info = new Info();
        info.title("API명세서")
                .description("JWT인증 적용된 API 문서")
                .version("v1.0.0");

        return new OpenAPI()
                .addSecurityItem(securityRequirement)
                .components(components);
    }
}
