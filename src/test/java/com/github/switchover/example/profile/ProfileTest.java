package com.github.switchover.example.profile;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * [Profile 환경 분리 테스트]
 *
 * @ActiveProfiles("dev") 로 특정 Profile을 활성화하여
 * Profile별 설정이 올바르게 적용되는지 검증한다.
 */
@SpringBootTest
@ActiveProfiles("dev")
class ProfileTest {

    @Value("${app.name}")
    private String appName;

    @Value("${app.datasource-type}")
    private String datasourceType;

    @Value("${server.port}")
    private int port;

    @Test
    @DisplayName("dev profile에서 app.name에 [DEV]가 포함된다")
    void devProfileAppName() {
        assertThat(appName).contains("DEV");
    }

    @Test
    @DisplayName("dev profile에서 포트가 8081이다")
    void devProfilePort() {
        assertThat(port).isEqualTo(8081);
    }

    @Test
    @DisplayName("dev profile에서 datasource-type이 H2 File이다")
    void devProfileDatasourceType() {
        assertThat(datasourceType).contains("File");
    }
}
