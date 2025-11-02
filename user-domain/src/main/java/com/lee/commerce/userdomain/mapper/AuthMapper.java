package com.lee.commerce.userdomain.mapper;

import com.lee.commerce.userdomain.dto.auth.LoginResponse;
import com.lee.commerce.userdomain.dto.auth.RegisterRequest;
import com.lee.commerce.userdomain.dto.auth.RegisterResponse;
import com.lee.commerce.userdomain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthMapper {

  @Mapping(target = "password", source = "encodedPassword")
  User toEntity(RegisterRequest request, String encodedPassword);

  RegisterResponse toRegisterResponse(User user, String token);

  LoginResponse toLoginResponse(User user, String token);

}