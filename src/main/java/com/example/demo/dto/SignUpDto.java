package com.example.demo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpDto {

//    @NotNull
    private String username;
//    @NotNull
    private String email;
//    @NotNull
    private String password;

}
