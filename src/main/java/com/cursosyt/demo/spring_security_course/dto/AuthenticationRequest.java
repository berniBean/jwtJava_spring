package com.cursosyt.demo.spring_security_course.dto;

import java.io.Serializable;

public class AuthenticationRequest implements Serializable {
    

    private String userName;
    private String password;

     
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
