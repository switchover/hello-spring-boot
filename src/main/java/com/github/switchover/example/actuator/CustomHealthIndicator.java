package com.github.switchover.example.actuator;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * [Actuator - 커스텀 HealthIndicator]
 * <p>
 * HealthIndicator를 구현하면 /actuator/health 응답에 자동으로 포함된다.
 * 외부 서비스(결제, 알림 등)의 상태를 헬스체크에 추가할 때 사용한다.
 * <p>
 * 확인: GET <a href="http://localhost:8080/actuator/health">http://localhost:8080/actuator/health</a>
 */
@Component
public class CustomHealthIndicator implements HealthIndicator {

    // 실제 서비스에서는 외부 API 호출이나 큐 상태 등을 체크한다.
    private boolean externalServiceAvailable = true;

    @Override
    public Health health() {
        if (externalServiceAvailable) {
            return Health.up()
                    .withDetail("externalService", "연결 정상")
                    .withDetail("latency", "12ms")
                    .build();
        }
        return Health.down()
                .withDetail("externalService", "연결 불가")
                .withDetail("reason", "Connection timeout")
                .build();
    }
}
