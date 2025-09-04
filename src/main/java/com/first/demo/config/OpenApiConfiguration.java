//package com.first.demo.config;
//
//
//import io.swagger.v3.oas.annotations.OpenAPIDefinition;
//import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
//import io.swagger.v3.oas.annotations.info.Contact;
//import io.swagger.v3.oas.annotations.info.Info;
//import io.swagger.v3.oas.annotations.info.License;
//import io.swagger.v3.oas.annotations.security.SecurityScheme;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//@OpenAPIDefinition(
//        info =@Info(
//                title = "V360 API",
//                version = "${spring.application.version}",
//                contact = @Contact(
//                        name = "Prudential do Brasil API Team",
//                        email = "pii.pbr.api.development@prudential.com",
//                        url = "https://www.prudentialdobrasil.com.br"
//                ),
//                license = @License(
//                        name = "01/01/2025", url = "https://www.prudentialdobrasil.com.br"
//                ),
//                termsOfService = "https://www.prudentialdobrasil.com.br",
//                description = "V360 Service API"
//        )
//)
//@SecurityScheme(
//        name = "Bearer Authentication",
//        type = SecuritySchemeType.HTTP,
//        bearerFormat = "JWT",
//        scheme = "bearer"
//)
//public class OpenApiConfiguration { }
