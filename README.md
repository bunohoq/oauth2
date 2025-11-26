# 🔐 Spring Boot OAuth2 Google Login

이 프로젝트는 **Spring Security + OAuth2 Client + Google Login**을 활용하여  
사용자가 계정 정보를 직접 입력하지 않고도 Google 계정으로 인증할 수 있는  
소셜 로그인 기능을 구현한 예제입니다.

---

# 📌 OAuth2란?

**OAuth2**는 사용자가 자신의 계정 정보(ID/비밀번호)를 직접 제공하지 않아도,  
제3자 애플리케이션이 사용자의 특정 리소스에 접근하도록 **권한을 위임**하는 개방형 표준 인증 프로토콜이다.

- 사용자가 직접 회원가입/로그인 → ❌  
- Google/Naver/Kakao 등 외부 인증 서버에서 인증 → ⭕  
- 내 서비스는 인증 후 전달받은 정보로 사용자 생성/로그인 처리

---

# 🗂 프로젝트 구조

### 📁 주요 파일 생성
```
src/main/java/com.test.oauth2/
├── controller/
│ └── MainController.java
├── config/
│ ├── SecurityConfig.java
│ └── CustomOAuth2LoginSuccessHandler.java
├── dto/
│ ├── UserDTO.java
│ ├── CustomOAuth2User.java
│ └── GoogleResponse.java
├── entity/
│ └── User.java
├── repository/
│ └── UserRepository.java
└── service/
└── CustomOAuth2UserService.java
```

```
src/main/resources/templates/
├── index.html
├── login.html
├── member.html
└── inc/
└── header.html
```
application.yml
build.gradle

yaml
코드 복사

---

# ⚙️ Google OAuth2 로그인 흐름

### 1) 로그인 버튼 클릭

/oauth2/authorization/google

yaml
코드 복사

Spring Security 내부 필터:

- `OAuth2AuthorizationRequestRedirectFilter`
- Google 로그인 페이지로 리다이렉트

---

### 2) 인증 완료 후 Redirect URL

Google이 인증이 완료된 사용자를 아래 URL로 보냄:

/login/oauth2/code/google

yaml
코드 복사

Spring Security 내부 필터:

- `OAuth2LoginAuthenticationFilter`
- Google이 전달한 인증 코드로 사용자 정보 요청

---

# 🔧 Google 로그인 개발 절차

## 1. Google Cloud Console 설정

1. "Google Cloud Console" 접속  
2. OAuth 동의 화면 생성  
3. OAuth2 클라이언트 ID 생성  
4. 아래 값을 프로젝트의 `application.yml`에 등록:

✔ 클라이언트 ID
✔ 클라이언트 Secret

yaml
코드 복사

---

# 🛠 SecurityConfig 설정

Spring Security에서 OAuth2 Client 활성화 및 로그인 URL 정의:

- OAuth2 로그인 설정
- CustomOAuth2UserService 연결
- 커스텀 성공 핸들러 등록(CustomOAuth2LoginSuccessHandler)

---

# 🧩 OAuth2 커스텀 처리 항목

### ✔ `CustomOAuth2UserService.java`
- Google에서 받아온 유저 정보를 `UserDTO` → `CustomOAuth2User` 로 변환  
- DB 저장 여부 확인  
- 신규 유저라면 회원 정보 추가 입력할 수 있도록 처리  
- 기존 유저는 자동 로그인

---

### ✔ `CustomOAuth2User.java`
- Spring Security의 `OAuth2User` 구현체  
- Google 응답을 커스텀 객체로 매핑

---

### ✔ `GoogleResponse.java`
- Google OAuth2 응답(JSON)을 파싱하는 DTO  
- name, email, picture 등 필요한 필드만 추출

---

### ✔ `CustomOAuth2LoginSuccessHandler.java`
- 로그인 성공 직후 수행되는 로직  
- 신규 유저인지? 기존 유저인지?  
- 페이지 이동을 다르게 처리

---

# 🗄 DB 처리 로직

## 🔹 첫 로그인 (신규)

1. Google 인증 완료  
2. 서비스 개입  
3. DB 조회 → 없음  
4. 추가 정보 입력 페이지로 이동  
5. 사용자 신규 저장  
6. 로그인 처리 완료

---

## 🔹 재로그인 (기존 유저)

1. Google 인증 완료  
2. 서비스 개입  
3. DB 조회 → 기존 유저 존재  
4. 바로 로그인 처리

---

# 📄 application.yml 설정

- OAuth2 client 설정
- client-id, client-secret
- redirect-uri
- scope
- provider 설정

> (실제 값은 보안상 `application.yml`에서 관리)

---

# 📃 build.gradle 설정

- Spring Boot Web  
- Spring Security  
- OAuth2 Client  
- Thymeleaf  
- JPA/Hibernate  
- Lombok  

데이터베이스 관련 설정은 임시로 주석 처리(DB 작업 제외 시)

---

# 🧪 템플릿 페이지 구성
```
| 파일 | 설명 |
|------|------|
| `index.html` | 메인 페이지 |
| `login.html` | 로그인 선택 페이지 (Google 버튼 포함) |
| `member.html` | 로그인 성공 후 보여주는 페이지 |
| `header.html` | 공통 헤더 |
```
---

# ✨ 요약
```
| 기능 | 설명 |
|------|------|
| Google OAuth2 로그인 | Spring Security OAuth2 Client 기반 |
| 최초 로그인 처리 | DB에 사용자 정보 저장 + 추가정보 입력 |
| 재로그인 처리 | 자동 로그인 |
| 커스텀 UserDetails | CustomOAuth2User |
| 성공 핸들러 적용 | 로그인 후 분기처리 |
| DTO/Service/Repository 구성 | 실무형 OAuth2 구조 |
```
---
