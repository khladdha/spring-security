package com.spring.security.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	/**
	 *
	 *	First, the CsrfFilter is invoked to protect against CSRF attacks.
	 *	Second, the authentication filters are invoked to authenticate the request.
	 *	Third, the AuthorizationFilter is invoked to authorize the request.
	 *
	 */

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(Customizer.withDefaults()) //Enables CSRF protection

            .httpBasic(Customizer.withDefaults()) //Enables HTTP Basic authentication

            .formLogin(Customizer.withDefaults()) //Enables form-based login

            .authorizeHttpRequests(
            		authorize -> authorize.requestMatchers("/v1/public/**").permitAll() //Allows access without authentication
            								.anyRequest().authenticated() //Requires authentication
            );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() { //Provides user details

        UserDetails user = User.builder()
                .username("kalpesh")
                .password(passwordEncoder().encode("password123"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public PasswordEncoder passwordEncoder() { //Encodes and verifies passwords
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
