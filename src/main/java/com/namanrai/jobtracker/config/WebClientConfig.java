package com.namanrai.jobtracker.config;

import org.springframework.context.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
@Configuration
public class WebClientConfig {
@Bean WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
