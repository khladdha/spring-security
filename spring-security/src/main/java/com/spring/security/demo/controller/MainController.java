package com.spring.security.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class MainController {
	/**
	 * BASIC END TO END FLOW
	 * 
	 * HTTP Request -----> Authorization: Basic credentials
	 * 		|
	 * DelegatingFilterProxy
	 * 		|
	 * FilterChainProxy
	 * 		|
	 * BasicAuthenticationFilter -----> Extracts username and password
	 * 		| 
	 * AuthenticationManager -----> Delegates authentication
	 * 		|
	 * AuthenticationProvider -----> Validates credentials using UserDetailsService and PasswordEncoder
	 * 		|
	 * Authentication successful 
	 * 		|
	 * SecurityContextHolder -----> Stores authenticated user information
	 * 		|
	 * AuthorizationFilter -----> Checks whether the user is allowed to access the endpoint
	 * 		|
	 * HelloController
	 * 		|
	 * Returns API response
	 * */
	@GetMapping("/hello")
    public String hello() {
        return "Hello! You are authenticated.";
    }

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello! This is a public API.";
    }

}
