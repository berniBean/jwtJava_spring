package com.cursosyt.demo.spring_security_course.config.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.cursosyt.demo.spring_security_course.entity.User;

import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import com.cursosyt.demo.spring_security_course.config.security.Filter.JwtAuthenticationFilter;
import com.cursosyt.demo.spring_security_course.util.Permission;
import com.cursosyt.demo.spring_security_course.util.Role;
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

                buildRequestMatchersRoleAuth(authReqConfig);

            })
        .build();

        return filterChain;
    }




    private void buildRequestMatchersRoleAuth(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry authReqConfig) {
        /***
         * 
         * Autorizacion de endpoints de productos
         * 
         */

         authReqConfig.requestMatchers(HttpMethod.GET,"/products")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name());

         authReqConfig.requestMatchers(HttpMethod.GET,"/products/{productId}")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name());                

         authReqConfig.requestMatchers(HttpMethod.POST,"/products")
         .hasRole(Role.ADMINISTRATOR.name());
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/products/{productId}")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name());      
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/products/{productId}/disable")
         .hasRole(Role.ADMINISTRATOR.name());                  
            



        /***
         * 
         * Autorizacion de endpoints de Categoririas
         * 
         */
         authReqConfig.requestMatchers(HttpMethod.GET,"/categories")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name());

         authReqConfig.requestMatchers(HttpMethod.GET,"/categories/{caregoryId}")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name());                  

         authReqConfig.requestMatchers(HttpMethod.POST,"/categories")
         .hasRole(Role.ADMINISTRATOR.name());  
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/categories/{caregoryId}")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name());    
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/categories/{caregoryId}/disable")
         .hasRole(Role.ADMINISTRATOR.name());     
          
/************************************************************************************************************************************** */                    


         authReqConfig.requestMatchers(HttpMethod.GET,"/auth/profile")
         .hasAnyRole(Role.ADMINISTRATOR.name(),
                     Role.ASSISTANT_ADMINISTRATOR.name(),
                     Role.CUSTOMER.name());     

/************************************************************************************************************************************** */
         /**
          * Authorizacion de endpoints públicos
          */
            authReqConfig.requestMatchers(HttpMethod.POST,"/customers").permitAll();
            authReqConfig.requestMatchers(HttpMethod.POST,"/auth/authenticate").permitAll(); 
            authReqConfig.requestMatchers(HttpMethod.GET,"/auth/validate-token").permitAll(); 

            authReqConfig.anyRequest().authenticated();

    }


    private void buildRequestMatchers(
            AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry authReqConfig) {
        /***
         * 
         * Autorizacion de endpoints de productos
         * 
         */

         authReqConfig.requestMatchers(HttpMethod.GET,"/products")
            .hasAuthority(Permission.READ_ALL_PRODUCTS.name());

         authReqConfig.requestMatchers(HttpMethod.GET,"/products/{productId}")
            .hasAuthority(Permission.READ_ONE_PRODUCT.name());                    

         authReqConfig.requestMatchers(HttpMethod.POST,"/products")
            .hasAuthority(Permission.CREATE_ONE_PRODUCT.name()); 
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/products/{productId}")
            .hasAuthority(Permission.UPDATE_ONE_PRODUCT.name());
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/products/{productId}/disable")
            .hasAuthority(Permission.DISABLE_ONE_PRODUCT.name());                    
            



        /***
         * 
         * Autorizacion de endpoints de Categoririas
         * 
         */
         authReqConfig.requestMatchers(HttpMethod.GET,"/categories")
            .hasAuthority(Permission.READ_ALL_CATEGORIES.name());

         authReqConfig.requestMatchers(HttpMethod.GET,"/categories/{caregoryId}")
            .hasAuthority(Permission.READ_ONE_CATEGORY.name());                    

         authReqConfig.requestMatchers(HttpMethod.POST,"/categories")
            .hasAuthority(Permission.CREATE_ONE_CATEGORY.name()); 
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/categories/{caregoryId}")
            .hasAuthority(Permission.UPDATE_ONE_CATEGORY.name());
            
         authReqConfig.requestMatchers(HttpMethod.PUT,"/categories/{caregoryId}/disable")
            .hasAuthority(Permission.DISABLE_ONE_CATEGORY.name());    
          
/************************************************************************************************************************************** */                    


         authReqConfig.requestMatchers(HttpMethod.GET,"/auth/profile")
            .hasAuthority(Permission.READ_MY_PROFILE.name());    

/************************************************************************************************************************************** */
         /**
          * Authorizacion de endpoints públicos
          */
            authReqConfig.requestMatchers(HttpMethod.POST,"/customers").permitAll();
            authReqConfig.requestMatchers(HttpMethod.POST,"/auth/authenticate").permitAll(); 
            authReqConfig.requestMatchers(HttpMethod.GET,"/auth/validate-token").permitAll(); 

            authReqConfig.anyRequest().authenticated();
    }
}
