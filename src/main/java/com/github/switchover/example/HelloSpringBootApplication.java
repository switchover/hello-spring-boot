package com.github.switchover.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * {@code @SpringBootApplication} = @Configuration + @EnableAutoConfiguration + @ComponentScan
 * <p>
 * [Auto Configuration]
 * {@code @EnableAutoConfiguration}이 classpath의 의존성을 분석해서 필요한 Bean을 자동으로 등록한다.
 * <p>
 * 예) spring-boot-starter-web이 있으면 → DispatcherServlet, TomcatServletWebServerFactory 자동 등록
 *     h2 + spring-data-jpa가 있으면  → DataSource, EntityManagerFactory 자동 등록
 */
@SpringBootApplication
public class HelloSpringBootApplication {

    public static void main(String[] args) {
        /*
         * [Embedded WAS]
         * SpringApplication.run()이 내장 Tomcat을 시작한다.
         * 별도 WAS 설치/배포 없이 java -jar hello-spring-boot.jar 만으로 실행 가능.
         */
        SpringApplication.run(HelloSpringBootApplication.class, args);
    }
}
