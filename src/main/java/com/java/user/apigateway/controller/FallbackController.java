package com.java.user.apigateway.controller;

import com.java.user.apigateway.util.JwtsUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api-gateway/fallback")
@RequiredArgsConstructor
public class FallbackController {

    @GetMapping("/users")
    public Mono<ResponseEntity<Map<String, Object>>> paymentFallback() {
        log.info("paymentFallback");
        Map<String, Object> body = new HashMap<>();
        body.put("message", "Users service temporarily unavailable");
        body.put("status", 503);

        return Mono.just(ResponseEntity.status(503).body(body));
    }
}
