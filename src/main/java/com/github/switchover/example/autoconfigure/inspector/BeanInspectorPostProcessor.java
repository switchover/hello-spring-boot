package com.github.switchover.example.autoconfigure.inspector;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.lang.NonNull;

import java.util.Arrays;
import java.util.List;

/**
 * 애플리케이션 시작 후 Auto Configuration이 등록한 주요 Bean 목록을 출력한다.
 * 실행 로그에서 Spring Boot가 자동으로 무엇을 구성했는지 확인할 수 있다.
 */
public class BeanInspectorPostProcessor implements BeanDefinitionRegistryPostProcessor {

    @Override
    public void postProcessBeanDefinitionRegistry(@NonNull BeanDefinitionRegistry registry) throws BeansException {
        List<String> autoConfigBeans = List.of(
            "dispatcherServlet",            // spring-boot-starter-web → DispatcherServlet
            "tomcatServletWebServerFactory", // spring-boot-starter-web → Embedded Tomcat
            "dataSource",                    // h2 + spring-data-jpa → H2 DataSource
            "entityManagerFactory",          // spring-data-jpa → JPA EntityManager
            "transactionManager",            // spring-data-jpa → PlatformTransactionManager
            "healthEndpoint",                // spring-boot-starter-actuator → /actuator/health
            "infoEndpoint"                   // spring-boot-starter-actuator → /actuator/info
        );

        System.out.println("\n========== [Auto Configuration] 자동 등록된 Bean 확인 ==========");
        autoConfigBeans.forEach(beanName -> {
            boolean exists = Arrays.asList(registry.getBeanDefinitionNames()).contains(beanName);
            System.out.printf("  %-40s → %s%n", beanName, exists ? "✅ 자동 등록됨" : "❌ 없음");
        });
        System.out.println("=================================================================\n");
    }

    @Override
    public void postProcessBeanFactory(@NonNull ConfigurableListableBeanFactory beanFactory) throws BeansException {
        // No additional processing needed for the BeanFactory in this case
    }
}
