package com.cursosyt.demo.spring_security_course.config.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.cursosyt.demo.spring_security_course.entity.User;

import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import com.cursosyt.demo.spring_security_course.config.security.Filter.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity

public class HttpSecurityConfig {
    

    @Autowired
    private AuthenticationProvider daoAuthenticationProvider;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration authConfig) throws Exception {
            return authConfig.getAuthenticationManager();
    }





    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        
        
        SecurityFilterChain filterChain = http
            .csrf(csrfConfig -> csrfConfig.disable())
            .sessionManagement(sessMagConfig -> sessMagConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(daoAuthenticationProvider)
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            .authorizeHttpRequests(authReqConfig -> {
               authReqConfig.requestMatchers(HttpMethod.POST,"/customers").permitAll();
               authReqConfig.requestMatchers(HttpMethod.POST,"/auth/authenticate").permitAll(); 
               authReqConfig.requestMatchers(HttpMethod.GET,"/auth/validate-token").permitAll(); 

               authReqConfig.anyRequest().authenticated();

            })
        .build();

        return filterChain;
    }
}
