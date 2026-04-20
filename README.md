# Laptop Shop Platform

Mono-repo theo kiến trúc microservices-first cho web bán laptop.

## Thành phần
- `gateway`: API Gateway định tuyến và xử lý lớp edge.
- `services/*`: các microservice nghiệp vụ.
- `frontend`: frontend tách riêng (HTML/CSS/JS), sẵn sàng migrate React.
- `infra`: docker compose, biến môi trường và script chạy local.
- `docs`: tài liệu chuẩn kiến trúc, coding standards và roadmap.

## Chạy nhanh
1. MySQL Docker: `docker compose -f infra/docker-compose.mysql.yml up -d`
2. Run service local với profile docker: `SPRING_PROFILES_ACTIVE=local-docker ./mvnw -pl services/auth-service spring-boot:run`
3. Hoặc dùng MySQL cài trực tiếp với profile direct: `SPRING_PROFILES_ACTIVE=local-direct ...`
