package com.lee.commerce.userdomain.controller;

import com.lee.commerce.userdomain.common.response.ApiResponse;
import com.lee.commerce.userdomain.dto.user.UserResponse;
import com.lee.commerce.userdomain.dto.user.UserUpdateRequest;
import com.lee.commerce.userdomain.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  @GetMapping("/profile")
  public ApiResponse<UserResponse> getCurrentUser(Authentication authentication) {
    Long userId = getUserId(authentication);
    UserResponse response = userService.getUser(userId);
    return ApiResponse.success(response);
  }

  @PutMapping("/profile")
  public ApiResponse<UserResponse> updateCurrentUser(Authentication authentication,
      @Valid @RequestBody UserUpdateRequest request) {
    Long userId = getUserId(authentication);
    UserResponse response = userService.updateUser(userId, request);
    return ApiResponse.success(response);
  }

  private Long getUserId(Authentication authentication) {
    return (Long) authentication.getPrincipal();
  }

}
