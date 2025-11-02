package com.lee.commerce.userdomain.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.lee.commerce.userdomain.dto.auth.RegisterResponse;
import com.lee.commerce.userdomain.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class AuthMapperTest {

  @Autowired
  private AuthMapper authMapper;

  @Test
  @Transactional
  void toRegisterResponse_토큰_매핑_확인() {
    User user = User.builder()
        .name("테스트유저")
        .email("test@test.com")
        .build();

    String testToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.test";

    RegisterResponse response = authMapper.toRegisterResponse(user, testToken);

    assertThat(response.getToken()).isEqualTo(testToken);
    assertThat(response.getName()).isEqualTo(user.getName());
    assertThat(response.getEmail()).isEqualTo(user.getEmail());
  }


}