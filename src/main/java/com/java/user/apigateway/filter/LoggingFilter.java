package com.java.user.apigateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class LoggingFilter implements GlobalFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String correlationId = UUID.randomUUID().toString();
        long start = System.currentTimeMillis();

        exchange.getResponse().getHeaders().add("X-Correlation-Id", correlationId);

        return chain.filter(exchange).then(
                Mono.fromRunnable(() -> {
                    long time = System.currentTimeMillis() - start;
                    log.info("[{}] {} {} - {} ms",
                            correlationId,
                            exchange.getRequest().getMethod(),
                            exchange.getRequest().getURI(),
                            time);
                })
        );
    }
}
