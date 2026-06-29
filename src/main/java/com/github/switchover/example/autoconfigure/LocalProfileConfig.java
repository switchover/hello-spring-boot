package com.github.switchover.example.autoconfigure;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * [Profile 데모 - @Profile("local")]
 * <p>
 * 이 설정 클래스는 active profile이 {@code local}일 때만 스프링 컨테이너에 등록된다.
 * 즉, {@code dev}나 {@code prod}로 실행하면 이 클래스의 Bean은 생성되지 않는다.
 * <p>
 * 활용 예:
 * - 로컬에서만 필요한 더미 데이터 로딩
 * - 개발용 로그/디버깅 설정
 * - H2 콘솔 안내 메시지
 */
@Configuration
@Profile("local")
public class LocalProfileConfig {

    private static final Logger log = LoggerFactory.getLogger(LocalProfileConfig.class);

    @Bean
    CommandLineRunner localProfileRunner() {
        return args -> log.info("[local profile] 로컬 전용 설정이 활성화되었습니다.");
    }
}

