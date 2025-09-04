//package com.first.demo.config;
//
//import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
//import io.swagger.v3.oas.annotations.security.SecurityScheme;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.convert.converter.Converter;
//import org.springframework.security.authentication.AbstractAuthenticationToken;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
//import org.springframework.security.web.SecurityFilterChain;
//
//import static java.util.Collections.emptyList;
//import static java.util.stream.Collectors.toList;
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
//@SecurityScheme(
//        name = "Bearer Authentication",
//        type = SecuritySchemeType.HTTP,
//        bearerFormat = "JWT",
//        scheme = "bearer"
//)
//public class SecurityConfiguration {
//    private static final String ROLES_KEY = "role";
//
//    @Bean
//    public SecurityFilterChain securityFilterChainOk(HttpSecurity http) throws Exception {
//
//        http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(
//                        authorizationManagerRequestMatcherRegistry -> authorizationManagerRequestMatcherRegistry
//                                .requestMatchers("/management/**", "/api/docs/**").permitAll().anyRequest().authenticated())
//                .oauth2ResourceServer(
//                        (oauth2) -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(grantedAuthoritiesExtractor())));
//
//        return http.build();
//    }
//
//    Converter<Jwt, AbstractAuthenticationToken> grantedAuthoritiesExtractor() {
//        var converter = new JwtAuthenticationConverter();
//
//        converter.setJwtGrantedAuthoritiesConverter(source -> {
//            var claims = source.getClaimAsStringList(ROLES_KEY);
//            if (claims == null) {
//                return emptyList();
//            }
//
//            return claims.stream().map(SimpleGrantedAuthority::new).collect(toList());
//        });
//
//        return converter;
//    }
//
//}