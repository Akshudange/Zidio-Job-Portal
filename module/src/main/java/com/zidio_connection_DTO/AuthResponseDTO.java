package com.zidio_connection_DTO;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
public class AuthResponseDTO {

    public String token;
    public String message;

    public AuthResponseDTO(String token, String message){
        this.token = token;
        this.message = message;
    }
}
