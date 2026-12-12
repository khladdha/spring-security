package com.spring.security.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class MainController {
	/**
	 * BASIC END TO END FLOW
	 * 
	 *POST /v1/login ==> Username + Password
	 *		|
	 *LoginController
	 *		|
	 *AuthenticationManager
	 *		|
	 *DaoAuthenticationProvider
	 *		|
	 *UserDetailsService
	 *		|
	 *Loads user details
	 *		|
	 *PasswordEncoder ==> Verifies password
	 *		|
	 *Authentication successful
	 *
	 *
	 *
	 *curl -i -X POST http://localhost:8080/v1/login -H "Content-Type: application/json" -d "{\"userName\":\"kalpesh\",\"password\":\"password123\"}"
	 * */
	
	private final AuthenticationManager authenticationManager;

    public MainController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }
    
	@GetMapping("/hello")
    public String hello() {
        return "Hello! You are authenticated.";
    }

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello! This is a public API.";
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request) {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(request.userName(),request.password());

        Authentication result = authenticationManager.authenticate(authentication);

        return ResponseEntity.ok("Login successful: "+result.getName());
    }

}

record LoginRequest(
	String userName,
	String password
) {}
