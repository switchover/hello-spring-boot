package com.github.switchover.example.autoconfigure;

import com.github.switchover.example.autoconfigure.inspector.BeanInspectorPostProcessor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

/**
 * [Auto Configuration 데모]
 * <p>
 * Spring Boot의 Auto Configuration 동작을 보여주는 컴포넌트.
 * application.properties에 demo.auto-config.show-beans=true 를 설정하면 활성화된다.
 * <p>
 * {@code @ConditionalOnProperty}: 특정 프로퍼티 값에 따라 Bean 등록 여부를 결정
 * → Auto Configuration 내부에서도 동일한 방식으로 Bean을 조건부 등록한다.
 */
@AutoConfiguration
@ConditionalOnProperty(name = "demo.auto-config.show-beans", havingValue = "true")
public class ExampleAutoConfiguration {

    @Bean
    BeanInspectorPostProcessor beanInspectorPostProcessor() {
        return new BeanInspectorPostProcessor();
    }
}
