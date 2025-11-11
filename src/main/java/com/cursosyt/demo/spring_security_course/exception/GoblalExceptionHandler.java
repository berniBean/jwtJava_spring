package com.cursosyt.demo.spring_security_course.exception;

import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cursosyt.demo.spring_security_course.dto.ApiError;

@RestControllerAdvice
public class GoblalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handlerGenericException(HttpServletRequest request, Exception ex){
        
        ApiError apiError = new ApiError();

        apiError.setBackendMessage(ex.getLocalizedMessage());
        apiError.setUrl(request.getRequestURL().toString());
        apiError.setMethod(request.getMethod());
        apiError.setMessage("Ha ocurrido un error inesperado, por favor contacte con el administrador");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiError);
    }


        @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handlerMethodArgumentNotValidException(HttpServletRequest request, 
                                                                        MethodArgumentNotValidException ex){
        
        ApiError apiError = new ApiError();

        apiError.setBackendMessage(ex.getLocalizedMessage());
        apiError.setUrl(request.getRequestURL().toString());
        apiError.setMethod(request.getMethod());
        apiError.setMessage("Error en la peticion enviada al servidor");
        apiError.setTimestamp(LocalDateTime.now());


        System.out.println(ex.getAllErrors().stream().map(each -> each.getDefaultMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

}
