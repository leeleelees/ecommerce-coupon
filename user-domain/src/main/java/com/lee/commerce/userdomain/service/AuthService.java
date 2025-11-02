package com.lee.commerce.userdomain.service;

import com.lee.commerce.userdomain.common.exception.ServiceException;
import com.lee.commerce.userdomain.common.exception.ServiceExceptionCode;
import com.lee.commerce.userdomain.dto.auth.LoginRequest;
import com.lee.commerce.userdomain.dto.auth.LoginResponse;
import com.lee.commerce.userdomain.dto.auth.RegisterRequest;
import com.lee.commerce.userdomain.dto.auth.RegisterResponse;
import com.lee.commerce.userdomain.entity.User;
import com.lee.commerce.userdomain.mapper.AuthMapper;
import com.lee.commerce.userdomain.repository.UserRepository;
import com.lee.commerce.userdomain.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final AuthMapper authMapper;
  private final PasswordEncoder passwordEncoder;
  private final JwtUtil jwtUtil;

  @Transactional
  public RegisterResponse register(RegisterRequest request) {
    if (userRepository.findByEmail(request.getEmail()).isPresent()) {
      throw new ServiceException(ServiceExceptionCode.ALREADY_EXISTS_EMAIL);
    }

    String encodedPassword = passwordEncoder.encode(request.getPassword());
    User user = authMapper.toEntity(request, encodedPassword);
    User savedUser = userRepository.save(user);

    String token = jwtUtil.generateToken(savedUser.getId());

    return authMapper.toRegisterResponse(savedUser, token);
  }

  public LoginResponse login(LoginRequest request) {
    User user = userRepository.findByEmail(request.getEmail())
        .orElseThrow(() -> new ServiceException(ServiceExceptionCode.INVALID_CREDENTIALS));

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
      throw new ServiceException(ServiceExceptionCode.INVALID_CREDENTIALS);
    }

    String token = jwtUtil.generateToken(user.getId());
    return authMapper.toLoginResponse(user, token);
  }

}
