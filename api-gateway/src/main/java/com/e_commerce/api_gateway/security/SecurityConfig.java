    package com.e_commerce.api_gateway.security;
    
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.security.config.web.server.ServerHttpSecurity;
    import org.springframework.security.web.server.SecurityWebFilterChain;
    @Configuration
    public class SecurityConfig {

        @Bean
        public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {

            http
                    .csrf(ServerHttpSecurity.CsrfSpec::disable)
                    .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                    .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                    .securityContextRepository(
                            org.springframework.security.web.server.context.NoOpServerSecurityContextRepository.getInstance()
                    )
                    .authorizeExchange(exchange -> exchange
                            .pathMatchers("/auth/**").permitAll()
                            .anyExchange().permitAll() // 🔥 IMPORTANT
                    );

            return http.build();
        }
    }
