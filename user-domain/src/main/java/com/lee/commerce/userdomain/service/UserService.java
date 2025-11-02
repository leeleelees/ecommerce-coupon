package com.lee.commerce.userdomain.service;

import com.lee.commerce.userdomain.common.exception.ServiceException;
import com.lee.commerce.userdomain.common.exception.ServiceExceptionCode;
import com.lee.commerce.userdomain.dto.user.UserResponse;
import com.lee.commerce.userdomain.dto.user.UserUpdateRequest;
import com.lee.commerce.userdomain.entity.User;
import com.lee.commerce.userdomain.mapper.UserMapper;
import com.lee.commerce.userdomain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final PasswordEncoder passwordEncoder;

  @Transactional
  public UserResponse getUser(Long id) {
    User user = userRepository.findById(id)
        .orElseThrow(() -> new ServiceException(ServiceExceptionCode.NOT_FOUND_USER));
    return userMapper.toUserResponse(user);
  }

  @Transactional
  public UserResponse updateUser(Long id, UserUpdateRequest request) {
    User user = userRepository.findById(id)
        .orElseThrow(() -> new ServiceException(ServiceExceptionCode.NOT_FOUND_USER));

    userRepository.findByEmail(request.getEmail())
        .filter(u -> !u.getId().equals(id))
        .ifPresent(u -> { throw new ServiceException(ServiceExceptionCode.ALREADY_EXISTS_EMAIL); });

    user.setName(request.getName());
    user.setEmail(request.getEmail());
    if (request.getPassword() != null && !request.getPassword().isBlank()) {
      String encodedPassword = passwordEncoder.encode(request.getPassword());
      user.setPassword(encodedPassword);
    }

    return userMapper.toUserResponse(user);
  }

  @Transactional
  public void deleteUser(Long id) {
    if (!userRepository.existsById(id)) {
      throw new ServiceException(ServiceExceptionCode.NOT_FOUND_USER);
    }
    userRepository.deleteById(id);
  }
  
}
