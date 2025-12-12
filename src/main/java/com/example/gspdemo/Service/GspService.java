package com.example.gspdemo.Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.gspdemo.Configuration.MasterIndiaConfig;
import reactor.core.publisher.Mono;

@Service
public class GspService {
	
	private final WebClient webClient;
    private final MasterIndiaConfig config;

    public GspService(@Qualifier("masterIndiaWebClient") WebClient webClient,
                      MasterIndiaConfig config) {
        this.webClient = webClient;
        this.config = config;
    }

	
	public Mono<String> requestOtp(){
		return webClient.get()
				.uri("/gsp/authenticate/requestOtp?gstin=" + config.getGstin())
				.retrieve()
				.bodyToMono(String.class);

	}
	
	public Mono<String> verifyOtp(String otp) {
	    return webClient.post()
	            .uri("/gsp/authenticate/verifyOtp")
	            .bodyValue(Map.of(
	                    "gstin", config.getGstin(),
	                    "otp", otp
	            ))
	            .retrieve()
	            .bodyToMono(String.class);
	}
	
	public Mono<String> generateAuthToken(String appKey) {

        return webClient.post()
                .uri("/gsp/authenticate/authToken")
                .bodyValue(Map.of(
                        "gstin", config.getGstin(),
                        "appKey", appKey    // this must be AES encrypted key
                ))
                .retrieve()
                .bodyToMono(String.class);
    }


}
