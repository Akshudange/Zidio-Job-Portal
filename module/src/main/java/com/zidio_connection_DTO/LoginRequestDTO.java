package com.zidio_connection_DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequestDTO {

    public String userEmail;
    public String password;

//    public LoginRequestDTO(){}
//
//    public LoginRequestDTO(String userEmail, String password){
//        this.userEmail = userEmail;
//        this.password = password;
    }

