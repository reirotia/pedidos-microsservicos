# Pedidos Microsserviços

Projeto de estudo: sistema de pedidos com microsserviços em **Spring Boot** e **Quarkus**, mensageria e deploy na **AWS**.

## Serviços

| Serviço | Framework | Responsabilidade |
|---|---|---|
| `catalogo-service` | Spring Boot | Produtos e estoque |
| `pedido-service` | Spring Boot | Criação e consulta de pedidos |
| `notificacao-service` | Quarkus | Reage a eventos de pedidos |

## Trilha de estudos (~5h/semana)

- [ ] **1. Fundamentos Spring Boot** — REST, JPA, PostgreSQL, validação, testes
- [ ] **2. Docker** — Dockerfile, docker-compose
- [ ] **3. Microsserviços** — comunicação entre serviços, gateway, resiliência
- [ ] **4. Quarkus** — notificacao-service, comparação com Spring, build nativo
- [ ] **5. Mensageria** — eventos assíncronos (Spring ↔ Quarkus)
- [ ] **6. AWS** — IAM, RDS, ECR/ECS, SQS, S3, CloudWatch
- [ ] **7. CI/CD** — GitHub Actions, observabilidade, documentação
- [ ] **8. Certificação AWS** — Cloud Practitioner / Developer Associate

## Stack

Java 25 · Spring Boot 4.2 · Maven · PostgreSQL · Docker
