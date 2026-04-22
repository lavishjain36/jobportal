package com.example.JobPortal.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthenticateDto {
    @NotBlank
   private String email;
    @NotBlank
   private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
