-- 애플리케이션 시작 시 자동으로 실행되는 초기 데이터
-- spring-boot-starter-data-jpa + H2 조합 시 classpath의 data.sql이 자동 실행됨 (Auto Configuration)

INSERT INTO products (name, price) VALUES ('노트북', 1500000);
INSERT INTO products (name, price) VALUES ('마우스', 35000);
INSERT INTO products (name, price) VALUES ('키보드', 89000);
INSERT INTO products (name, price) VALUES ('모니터', 450000);
