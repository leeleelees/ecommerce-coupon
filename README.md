# e-commerce-coupon

## 📝 프로젝트 소개
Spring Boot 기반의 MSA 구조로 구현한 이커머스 쿠폰 플랫폼입니다.
쿠폰, 상품, 사용자 도메인을 독립적인 서비스로 분리하고, 각 도메인은 독립적으로 동작합니다.

<br>

## 🏗️ 아키텍처
```
├── api-gateway/        # API Gateway
├── coupon-domain/      # 쿠폰 서비스
├── user-domain/        # 사용자 서비스 (인증/인가)
├── product-domain/     # 상품 서비스
└── docker-compose.yaml
```

<br>

## ✨ 구현 기능

### Coupon Domain
* ✅ 쿠폰 CRUD (생성, 수정, 삭제, 조회)
* ✅ QueryDSL 기반 동적 검색 및 다중 필드 정렬
* ✅ 쿠폰 발급 및 유효성 검증
* ✅ 적용 대상별 필터링
* ✅ 커서/오프셋 페이지네이션

### Product Domain
* ✅ 상품 검색 (QueryDSL)
* ✅ 커서 기반 페이지네이션
* ✅ 다중 필드 정렬

### User Domain
* ✅ 회원가입 (비밀번호 암호화)
* ✅ 로그인 (JWT 토큰 발급)
* ✅ 사용자 조회/수정/삭제
* ✅ Spring Security + JWT 인증

<br>

## 🛠️ 기술 스택
* **Backend:** Java 17, Spring Boot 3.x
* **Security:** Spring Security, JWT
* **ORM:** Spring Data JPA, QueryDSL
* **Database:** MySQL, Flyway
* **Build:** Gradle (멀티 모듈)
* **기타:** Lombok, Password Encoding

<br>

## 📊 주요 구현 내용

### 인증/인가 (User Domain)
* JWT 기반 토큰 인증
* BCrypt 비밀번호 암호화
* Spring Security 설정

### 발급 가능한 쿠폰 조회
* QueryDSL 조건 검색 (유효기간, 수량)
* Service 레벨 필터링 (중복 발급, 적용 대상)
* 커서 기반 페이지네이션

### QueryDSL 동적 검색
* 복잡한 검색 조건 처리
* 다중 필드 정렬
* 페이지네이션 최적화

<br>

## 🚀 실행 방법
```bash
git clone https://github.com/leeleelees/commerce-coupon.git
./gradlew build
./gradlew bootRun
```

<br>

## 📋 개발 현황

### ✅ 완료
* Coupon CRUD 및 검색
* 쿠폰 발급 기본 로직 (🚧 일부 검증 미완)
* Product 검색
* User 인증/인가 (JWT)

### 🚧 진행 중
* 쿠폰 발급 기능 (CouponUser 생성)
* 쿠폰 사용 기능
* 도메인 간 통신

### 📝 예정
* Redis 캐싱
* 테스트 코드
* Docker 배포