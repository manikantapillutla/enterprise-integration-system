package com.e_commerce.api_gateway.security;

import io.jsonwebtoken.Claims;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

//@Component
//public class JwtAuthenticationFilter implements WebFilter {
//
//    private final JwtUtil jwtUtil;
//
//    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }
//
////    @Override
////    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
////
////        String path = exchange.getRequest().getURI().getPath();
////        System.out.println("👉 Gateway Path: " + path);
////
////        if (path.startsWith("/auth")) {
////            return chain.filter(exchange);
////        }
////
////        String authHeader = exchange.getRequest()
////                .getHeaders()
////                .getFirst(HttpHeaders.AUTHORIZATION);
////
////        System.out.println("👉 Authorization Header: " + authHeader);
////
////        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
////            System.out.println("❌ Missing or invalid Authorization header");
////            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
////            return exchange.getResponse().setComplete();
////        }
////
////        String token = authHeader.substring(7);
////
////        try {
////            jwtUtil.validateToken(token);
////            System.out.println("✅ JWT validated successfully");
////        } catch (Exception e) {
////            System.out.println("❌ JWT validation failed: " + e.getMessage());
////            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
////            return exchange.getResponse().setComplete();
////        }
////
////        return chain.filter(exchange);
////    }
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//
//        String path = exchange.getRequest().getURI().getPath();
//
//        // Allow auth APIs
//        if (path.startsWith("/auth")) {
//            return chain.filter(exchange);
//        }
//
//        String authHeader = exchange.getRequest()
//                .getHeaders()
//                .getFirst(HttpHeaders.AUTHORIZATION);
//
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        String token = authHeader.substring(7);
//
//        try {
//            Claims claims = jwtUtil.validateToken(token);
//
//            // 🔑 Extract user info
//            String username = claims.getSubject();
//            String role = claims.get("role", String.class);
//
//            // 🔁 Forward headers to downstream service
//            exchange = exchange.mutate()
//                    .request(request -> request
//                            .header("X-USER-NAME", username)
//                            .header("X-USER-ROLE", role)
//                    )
//                    .build();
//
//        } catch (Exception e) {
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        return chain.filter(exchange);
//    }
//
//
//}
@Component
public class JwtAuthenticationFilter implements WebFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();
        String method = exchange.getRequest().getMethod().name();

        // Allow public endpoints (no authentication required)
        if (path.startsWith("/auth") || 
            path.equals("/users/register") || 
            path.equals("/users/login") || 
            path.equals("/users/refresh") || 
            path.equals("/users/logout")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        // 🔴 401 - Missing or invalid token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return unauthorized(exchange, "Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);

        try {
            Claims claims = jwtUtil.validateToken(token);

            String username = claims.getSubject();
            String role = claims.get("role", String.class);

            // 🔐 ROLE-BASED ACCESS (Gateway-level)
            if (isAdminOnly(path, method) && !"ADMIN".equals(role)) {
                return forbidden(exchange, "ADMIN role required");
            }

            // Forward user info to downstream service
            exchange = exchange.mutate()
                    .request(r -> r
                            .header("X-USER-NAME", username)
                            .header("X-USER-ROLE", role)
                    )
                    .build();

        } catch (Exception e) {
            return unauthorized(exchange, "Invalid or expired JWT token");
        }

        return chain.filter(exchange);
    }

    // ================= HELPER METHODS =================

    private boolean isAdminOnly(String path, String method) {
        return (path.startsWith("/products") || path.startsWith("/categories"))
                && (method.equals("POST") || method.equals("PUT") || method.equals("DELETE"));
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        return writeResponse(exchange, HttpStatus.UNAUTHORIZED, message);
    }

    private Mono<Void> forbidden(ServerWebExchange exchange, String message) {
        return writeResponse(exchange, HttpStatus.FORBIDDEN, message);
    }

    private Mono<Void> writeResponse(ServerWebExchange exchange,
                                     HttpStatus status,
                                     String message) {

        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);

        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders()
                .setContentType(MediaType.TEXT_PLAIN);

        return exchange.getResponse()
                .writeWith(Mono.just(exchange.getResponse()
                        .bufferFactory()
                        .wrap(bytes)));
    }
}
