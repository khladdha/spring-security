package com.spring.security.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class MainController {
	
	/**
	 * curl -i -u user:<<password from console>> http://localhost:8080/v1/hello
	 * */
	@GetMapping("/hello")
	public void sayHello() {
		System.out.println("hello .....");
	}

}
