package com.archit.libraryhub.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/users/register",
                                "/users/login" ,
                                "/users/refresh" ,
                                "/users/logout")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/users/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/borrow/all")
                        .hasAnyRole("ADMIN" , "LIBRARIAN")

                        .requestMatchers(HttpMethod.GET, "/books/**").permitAll()

                        .requestMatchers(HttpMethod.POST, "/books")
                        .hasRole("LIBRARIAN")

                        .requestMatchers(HttpMethod.PUT, "/books/**")
                        .hasRole("LIBRARIAN")

                        .requestMatchers(HttpMethod.DELETE, "/books/**")
                        .hasRole("LIBRARIAN")

                        .requestMatchers(HttpMethod.POST, "/borrow")
                        .hasRole("MEMBER")

                        .requestMatchers(HttpMethod.POST, "/borrow/return")
                        .hasRole("MEMBER")

                        .requestMatchers(HttpMethod.GET, "/borrow/history")
                        .hasRole("MEMBER")

                        .anyRequest().authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .addFilterBefore(jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }
}