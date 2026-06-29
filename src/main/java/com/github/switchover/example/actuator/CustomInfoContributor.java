package com.github.switchover.example.actuator;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * [Actuator - 커스텀 InfoContributor]
 * <p>
 * InfoContributor를 구현하면 /actuator/info 응답에 정보를 추가할 수 있다.
 * 배포 시각, 버전, 담당팀 등 운영 정보를 노출할 때 사용한다.
 * <p>
 * 확인: GET <a href="http://localhost:8080/actuator/info">http://localhost:8080/actuator/info</a>
 */
@Component
public class CustomInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("seminar", Map.of(
            "title", "Spring Boot 시작하기",
            "topics", new String[]{
                "Auto Configuration",
                "Starter 의존성 관리",
                "Embedded WAS",
                "Profile 환경 분리",
                "Actuator"
            },
            "startedAt", LocalDateTime.now().toString()
        ));
    }
}
