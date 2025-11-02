package com.lee.commerce.userdomain.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {

  @NotBlank(message = "이름은 필수입니다")
  String name;

  @NotBlank(message = "이메일은 필수입니다")
  @Email(message = "올바른 이메일 형식이 아닙니다")
  String email;

  @Pattern(regexp = "^.{8,}$", message = "비밀번호는 최소 8자 이상이어야 합니다")
  String password;

}
