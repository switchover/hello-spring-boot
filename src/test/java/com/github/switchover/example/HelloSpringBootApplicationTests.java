package com.github.switchover.example;

import com.github.switchover.example.product.ProductRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * [Auto Configuration + Embedded WAS 테스트]
 *
 * @SpringBootTest(webEnvironment = RANDOM_PORT):
 * - 실제 Embedded Tomcat을 랜덤 포트로 기동
 * - 전체 ApplicationContext 로드 (Auto Configuration 포함)
 * - 실제 HTTP 요청을 통해 통합 테스트 수행
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloSpringBootApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ProductRepository productRepository;

    @Test
    @DisplayName("ApplicationContext가 정상적으로 로드된다 (Auto Configuration 검증)")
    void contextLoads() {
        // Auto Configuration이 정상 동작하면 ApplicationContext 로드 성공
    }

    @Test
    @DisplayName("data.sql 초기 데이터가 자동으로 적재된다")
    void initialDataLoaded() {
        long count = productRepository.count();
        assertThat(count).isGreaterThan(0);
    }

    @Test
    @DisplayName("상품 목록 API가 정상 응답한다")
    void productListReturnsOk() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/products", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    @DisplayName("Actuator health 엔드포인트가 UP 상태를 반환한다")
    void actuatorHealthIsUp() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/actuator/health", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("UP");
    }

    @Test
    @DisplayName("Actuator info 엔드포인트가 응답한다")
    void actuatorInfoResponds() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/actuator/info", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("seminar");
    }
}
