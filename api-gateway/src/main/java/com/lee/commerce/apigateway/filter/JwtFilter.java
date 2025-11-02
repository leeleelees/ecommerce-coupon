package com.lee.commerce.apigateway.filter;

import com.lee.commerce.apigateway.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtFilter implements GlobalFilter, Ordered {

  private final JwtUtil jwtUtil;

  @Override
  public Mono<Void> filter(ServerWebExchange exchange,
      org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {
    String path = exchange.getRequest().getPath().toString();

    if (path.startsWith("/api/auth")) {
      return chain.filter(exchange);
    }

    String auth = exchange.getRequest().getHeaders().getFirst("Authorization");

    if (auth == null || !auth.startsWith("Bearer ")) {
      exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
      return exchange.getResponse().setComplete();
    }

    String token = auth.substring(7);
    if (!jwtUtil.validateToken(token)) {
      exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
      return exchange.getResponse().setComplete();
    }

    Long userId = jwtUtil.getUserIdFromJwtToken(token);
    if (userId != null) {
      exchange.getAttributes().put("X-User-Id", userId);
    }

    return chain.filter(exchange);
  }

  @Override
  public int getOrder() {
    return -1;
  }

}
