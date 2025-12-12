package com.example.gspdemo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.gspdemo.Service.GspService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/gsp")
public class MasterIndiaController {
	
	@Autowired
	private  GspService service;
	
	 @GetMapping("/request-otp")
	 public Mono<String> requestOtp() {
	        return service.requestOtp();
	    }
	 @PostMapping("/verify-otp")
	 public Mono<String> verifyOtp(@RequestParam String otp) {
	        return service.verifyOtp(otp);
	    }
	 
	 @PostMapping("/generate-auth-token")
	 public Mono<String> generateAuthToken(@RequestParam String appKey) {
	        return service.generateAuthToken(appKey);
	    }


}
