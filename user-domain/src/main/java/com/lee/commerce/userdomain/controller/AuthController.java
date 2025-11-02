package com.lee.commerce.userdomain.controller;

import com.lee.commerce.userdomain.common.response.ApiResponse;
import com.lee.commerce.userdomain.common.response.ResponseCode;
import com.lee.commerce.userdomain.dto.auth.LoginRequest;
import com.lee.commerce.userdomain.dto.auth.LoginResponse;
import com.lee.commerce.userdomain.dto.auth.RegisterRequest;
import com.lee.commerce.userdomain.dto.auth.RegisterResponse;
import com.lee.commerce.userdomain.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService authService;

  @PostMapping("/signup")
  public ApiResponse<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {
    RegisterResponse response = authService.register(request);
    return ApiResponse.success(response);
  }

  @PostMapping("/login")
  public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
    LoginResponse response = authService.login(request);
    return ApiResponse.success(response);
  }

  @PostMapping("/logout")
  public ApiResponse<String> logout() {
    return ApiResponse.success(ResponseCode.LOGOUT_SUCCESS);
  }

}
