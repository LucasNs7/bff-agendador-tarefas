## Introdução ao sistema

- Este repositório contém um sistema distribuído de alta escalabilidade, composto por **3 APIs REST independentes** (usuario, agendador-tarefas e notificacoes) e um
**BFF (Backend-For-Frontend)**, desenhados para otimizar a comunicação entre o frontend e os serviços internos.

---

## Arquitetura do Sistema

- O sistema utiliza o padrão **BFF** para orquestrar chamadas via **Spring Cloud OpenFeign**, reduzindo a carga e o número de requisições diretas entre o cliente e os microsserviços.

```mermaid
graph TD
    A[Frontend Client] -->|HTTP / JSON| B(BFF Orchestrator)
    B -->|OpenFeign| C[User API]
    B -->|OpenFeign| D[Tasks API]
    B -->|OpenFeign| E[Notification API]
    C --> F[(PostgreSQL)]
    D --> G[(MongoDB)]
    E --> H[Spring Scheduling / SMTP]
```

## Componentes:

- BFF: Orquestrador central que agrega dados e simplifica o consumo de APIs.

- User API: Gestão de usuários com persistência relacional (PostgreSQL).

- Tasks API: Gerenciamento de tarefas com persistência não-relacional (MongoDB).

- Notification API: Motor assíncrono para envio de e-mails via SMTP com suporte a templates.

## Tecnologias e Funcionalidades:

- Stack: Java 17+, Spring Boot 3.x, Spring Cloud OpenFeign.

- Autenticação: Spring Security com JWT.

- Processamento Assíncrono: Spring Scheduling (Cron Jobs) para varredura de tarefas pendentes e envio de e-mails, com controle de idempotência para evitar duplicidade.

- Qualidade de Código: Implementação baseada em Clean Architecture, DTOs, Custom Errors, Exception Handlers e Injeção de Dependência.

- DevOps: Pipeline de CI/CD com GitHub Actions e conteinerização total com Docker / Docker Compose.

- Documentação: Padronização via Swagger/OpenAPI 3.

## Documentação da API (Swagger):

- Uma vez que os containers estejam rodando, a documentação interativa para teste do serviço estará disponível em:

- BFF Gateway: http://localhost:8083/swagger-ui.html
