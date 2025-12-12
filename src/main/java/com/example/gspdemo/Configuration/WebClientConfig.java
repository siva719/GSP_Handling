package com.example.gspdemo.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient masterIndiaWebClient(MasterIndiaConfig config) {
    	 return WebClient.builder()
                 .baseUrl(config.getBaseUrl())
                 .defaultHeader("client_id", config.getClientId())
                 .defaultHeader("client_secret", config.getClientSecret())
                 .defaultHeader("username", config.getUsername())
                 .build();
    }    
}
