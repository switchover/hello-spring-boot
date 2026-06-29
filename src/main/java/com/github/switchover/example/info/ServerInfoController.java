package com.github.switchover.example.info;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Map;

/**
 * [Profile 환경 분리 데모]
 * <p>
 * 현재 활성 Profile과 Profile별 설정값을 반환한다.
 * 실행 방법:
 *   기본(local):  ./mvnw spring-boot:run
 *   dev  profile: ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
 *   prod profile: ./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
 * <p>
 * JAR 실행 시:
 *   java -jar hello-spring-boot.jar --spring.profiles.active=prod
 */
@RestController
@RequestMapping("/api/info")
public class ServerInfoController {

    private final Environment environment;

    // @Value로 Profile별 프로퍼티 주입
    @Value("${app.name}")
    private String appName;

    @Value("${app.description}")
    private String appDescription;

    @Value("${app.datasource-type}")
    private String datasourceType;

    public ServerInfoController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping
    public Map<String, Object> info() {
        return Map.of(
            "activeProfiles", Arrays.asList(environment.getActiveProfiles()),
            "appName", appName,
            "appDescription", appDescription,
            "datasourceType", datasourceType,
            "port", environment.getProperty("server.port", "8080")
        );
    }
}
