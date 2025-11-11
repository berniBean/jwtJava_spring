package com.cursosyt.demo.spring_security_course.exception;

public class NewInvalidPasswordException extends RuntimeException {
    public NewInvalidPasswordException() {
    }
    
    
    public NewInvalidPasswordException(String message){
        super(message);
    }

    public NewInvalidPasswordException(String message, Throwable cause){
        super(message, cause);
    }

}
