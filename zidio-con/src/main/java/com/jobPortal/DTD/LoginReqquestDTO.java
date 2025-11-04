package com.jobPortal.DTD;

public class LoginReqquestDTO {

    public String userEmail;
    public String password;

    public LoginReqquestDTO(){}

    public LoginReqquestDTO(String userEmail,String password){
        this.userEmail=userEmail;
        this.password=password;
    }
}
