package com.github.switchover.example.autoconfigure;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * [Auto Configuration - @ConditionalOnMissingBean 패턴]
 * <p>
 * Spring Boot Auto Configuration의 핵심 원칙:
 * "개발자가 직접 정의한 Bean이 없을 때만 자동 등록한다"
 * <p>
 * {@code @ConditionalOnMissingBean} → 같은 타입의 Bean이 이미 있으면 이 Bean은 등록하지 않음
 * 개발자가 MessageService를 직접 Bean으로 등록하면 이 설정은 무시된다.
 */
@Configuration
public class CustomBannerConfig {

    @Bean
    @ConditionalOnMissingBean(MessageService.class)
    public MessageService defaultMessageService() {
        // 개발자가 별도로 MessageService를 등록하지 않았을 때 기본 구현체 사용
        return () -> "Hello, Spring Boot! (기본 메시지)";
    }
}
