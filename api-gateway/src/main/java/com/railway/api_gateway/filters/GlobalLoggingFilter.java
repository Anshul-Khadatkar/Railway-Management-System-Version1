package com.railway.api_gateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Component
public class GlobalLoggingFilter implements GlobalFilter, Ordered {

    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);

        // Log incoming request
        log.info("=== INCOMING REQUEST ===");
        log.info("Timestamp: {}", timestamp);
        log.info("Method: {}", request.getMethod());
        log.info("Path: {}", request.getPath().value());
        log.info("URI: {}", request.getURI());
        log.info("Headers: {}", request.getHeaders());

        // Extract service name from path
        String serviceName = extractServiceName(request.getPath().value());
        log.info("Routed Service: {}", serviceName);

        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            ServerHttpResponse response = exchange.getResponse();

            // Log response
            log.info("=== OUTGOING RESPONSE ===");
            log.info("Timestamp: {}", LocalDateTime.now().format(TIMESTAMP_FORMATTER));
            log.info("Status Code: {}", response.getStatusCode());
            log.info("Response Headers: {}", response.getHeaders());
            log.info("========================");
        }));
    }

    private String extractServiceName(String path) {
        if (path.startsWith("/api/")) {
            String[] pathSegments = path.split("/");
            if (pathSegments.length >= 3) {
                String service = pathSegments[2];
                return service.toUpperCase() + "-SERVICE";
            }
        }
        return "UNKNOWN-SERVICE";
    }

    @Override
    public int getOrder() {
        return -1; // High priority to log first
    }
}