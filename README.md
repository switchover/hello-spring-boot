# Spring Boot 세미나 예제 프로젝트

Spring Boot의 핵심 5가지 개념을 실습할 수 있는 예제 프로젝트입니다.

---

## 다루는 주제

| # | 주제                     | 핵심 포인트                                   |
|---|------------------------|------------------------------------------|
| 1 | **Auto Configuration** | classpath 의존성 분석 등 → Bean 자동 등록          |
| 2 | **Starter 의존성 관리**     | `spring-boot-starter-*` 하나로 관련 의존성 일괄 관리 |
| 3 | **Embedded WAS**       | Tomcat이 JAR 안에 내장 → `java -jar`로 바로 실행   |
| 4 | **Profile 환경 분리**      | `application-{profile}.yml`로 환경별 설정 분리   |
| 5 | **Actuator**           | 모니터링 엔드포인트 자동 제공                         |

---

## 실행 방법

### 기본 (local profile)
```bash
./mvnw spring-boot:run
```

### dev profile
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### prod profile
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

### Fat JAR 빌드 후 실행 (Embedded WAS 데모)
```bash
./mvnw clean package
java -jar target/hello-spring-boot-0.1.0-SNAPSHOT.jar
java -jar target/hello-spring-boot-0.1.0-SNAPSHOT.jar --spring.profiles.active=prod
```

---

## 주요 엔드포인트

### 비즈니스 API
| Method | URL                  | 설명                     |
|--------|----------------------|------------------------|
| GET    | `/api/products`      | 상품 목록                  |
| GET    | `/api/products/{id}` | 상품 단건 조회               |
| POST   | `/api/products`      | 상품 등록                  |
| PUT    | `/api/products/{id}` | 상품 수정                  |
| DELETE | `/api/products/{id}` | 상품 삭제                  |
| GET    | `/api/info`          | 현재 활성 Profile 및 설정값 확인 |

### Actuator 엔드포인트
| URL                  | 설명                                      |
|----------------------|-----------------------------------------|
| `/actuator`          | 사용 가능한 엔드포인트 목록                         |
| `/actuator/health`   | 헬스체크 (커스텀 HealthIndicator 포함)           |
| `/actuator/info`     | 앱 정보 (커스텀 InfoContributor 포함)           |
| `/actuator/metrics`  | JVM, HTTP 요청 등 메트릭                      |
| `/actuator/env`      | 전체 환경변수 및 설정값                           |
| `/actuator/beans`    | 등록된 모든 Bean 목록 (Auto Configuration 확인용) |
| `/actuator/mappings` | 등록된 URL 매핑 목록                           |
| `/h2-console`        | H2 데이터베이스 콘솔 (local/dev)                |

---

## 프로젝트 구조

```
src/main/java/com/github/switchover/example/
├── HelloSpringBootApplication.java     # @SpringBootApplication + main()
├── autoconfigure/
│   ├── ExampleAutoConfiguration.java   # [주제1] 자동 등록된 Bean 출력 데모
│   ├── CustomBannerConfig.java         # [주제1] @ConditionalOnMissingBean 패턴
│   └── MessageService.java
├── product/
│   ├── Product.java                    # JPA Entity (Auto Configuration으로 자동 관리)
│   ├── ProductRepository.java          # Spring Data JPA Repository
│   ├── ProductController.java          # REST API
│   └── ProductRequest.java
├── info/
│   └── ServerInfoController.java       # [주제4] 현재 Profile 및 설정값 API
└── actuator/
    ├── CustomHealthIndicator.java      # [주제5] /actuator/health 커스텀 항목
    └── CustomInfoContributor.java      # [주제5] /actuator/info 커스텀 항목

src/main/resources/
├── application.yml                     # 공통 + local profile 설정
├── application-dev.yml                 # [주제4] dev profile 설정
├── application-prod.yml                # [주제4] prod profile 설정
├── data.sql                            # 초기 데이터 (Auto Configuration으로 자동 실행)
└── banner.txt                          # 커스텀 시작 배너
```

---

## 세미나 데모 시나리오

### 1. Auto Configuration 확인
```
# 애플리케이션 시작 로그에서 아래 메시지 확인
# application.yml: demo.auto-config.show-beans: true

========== [Auto Configuration] 자동 등록된 Bean 확인 ==========
  dispatcherServlet                        → ✅ 자동 등록됨
  tomcatServletWebServerFactory            → ✅ 자동 등록됨
  dataSource                               → ✅ 자동 등록됨
  ...

# 전체 Bean 목록: GET /actuator/beans
```

### 2. Starter 의존성 확인
```
# pom.xml에서 spring-boot-starter-web 하나가 가져오는 의존성 확인
./mvnw dependency:tree
```

### 3. Embedded WAS
```bash
# Fat JAR 안에 Tomcat이 포함됨을 확인
./mvnw clean package
jar tf target/hello-spring-boot-0.1.0-SNAPSHOT.jar | grep tomcat-embed
```

### 4. Profile 환경 분리
```bash
# local: 포트 8080, H2 In-Memory
curl http://localhost:8080/api/info

# dev: 포트 8081, H2 File
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
curl http://localhost:8081/api/info
```

### 5. Actuator
```bash
# 헬스체크 (커스텀 HealthIndicator 포함)
curl http://localhost:8080/actuator/health

# 앱 정보 (커스텀 InfoContributor 포함)
curl http://localhost:8080/actuator/info

# 메트릭
curl http://localhost:8080/actuator/metrics/http.server.requests
```
