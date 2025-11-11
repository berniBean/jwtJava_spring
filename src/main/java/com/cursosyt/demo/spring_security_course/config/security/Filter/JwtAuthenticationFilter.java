package com.cursosyt.demo.spring_security_course.config.security.Filter;

import java.io.IOException;
import java.security.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cursosyt.demo.spring_security_course.exception.ObjectNotFoundException;
import com.cursosyt.demo.spring_security_course.service.auth.JwtService;
import com.cursosyt.demo.spring_security_course.service.impl.UserServiceImpl;

import org.springframework.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;




@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserServiceImpl userService;



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        //1. Obtener encabezado http autorization
        String authorizationHeader = request.getHeader("Authorization");
        if(!StringUtils.hasText( authorizationHeader) || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }


        //2.Obtener Token JWT desde el encabezado
        String jwt = authorizationHeader.split(" ")[1];



        //3.Obtener el Subject/username desde el token
        String username = jwtService.extractUserName(jwt);

        //4.Setter object authentication dentro de security context holder
        
        UserDetails userDetails = userService.findByUsername(username)
                .orElseThrow(()-> new ObjectNotFoundException("User not found + username: " + username));
        
        
        UsernamePasswordAuthenticationToken authenticationToken = 
                new UsernamePasswordAuthenticationToken(
                    username,
                    null,
                    userDetails.getAuthorities()
                );

        authenticationToken.setDetails(new WebAuthenticationDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        //5. Continuar con el siguiente filtro en la cadena

        filterChain.doFilter(request, response);
    } 





}


