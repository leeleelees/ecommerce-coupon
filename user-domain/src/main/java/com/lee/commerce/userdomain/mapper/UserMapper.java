package com.lee.commerce.userdomain.mapper;

import com.lee.commerce.userdomain.dto.user.UserResponse;
import com.lee.commerce.userdomain.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

  UserResponse toUserResponse(User user);

}
