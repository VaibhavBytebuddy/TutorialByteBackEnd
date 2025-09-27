package com.example.demo.mapper;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.SignUpDto;
import com.example.demo.model.User;
import org.mapstruct.Mapper;

@Mapper
public interface UserMapper {

    SignUpDto toDto(User user);
    User toEntity(SignUpDto dto);



}
