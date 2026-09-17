# ServiceHub API

API REST acadêmica para uma plataforma de contratação de serviços. Ela demonstra arquitetura em camadas, persistência PostgreSQL, migrations com Flyway, validação de entradas e documentação OpenAPI.

## Tecnologias

- Java 21, Spring Boot 3.4, Maven
- Spring Web, Spring Data JPA e Bean Validation
- PostgreSQL e Flyway
- Springdoc OpenAPI / Swagger UI
- Docker Compose

JWT não foi implementado: o enunciado o condiciona à etapa específica de segurança/autenticação, que não está definida neste repositório. Não há endpoint de login nem rotas artificialmente protegidas.

## Modelo e relacionamento

- `users`: usuários, que podem atuar como prestadores ou clientes.
- `services`: cada serviço pertence a um prestador (`services.provider_id -> users.id`).
- `service_requests`: relaciona um serviço a um cliente (`service_id -> services.id`, `client_id -> users.id`) e possui status controlado.
- `reviews`: uma avaliação por solicitação, feita por um usuário (`request_id -> service_requests.id`, `reviewer_id -> users.id`).

As entidades e as migrations das quatro tabelas estão prontas. O CRUD REST completo desta entrega é o dos recursos `users` e `services`, que é o mínimo explicitamente exigido pelo enunciado.

## Como executar

Pré-requisitos: Java 21, Maven e Docker.

```bash
docker compose up -d
mvn spring-boot:run
```

A aplicação usa `jdbc:postgresql://localhost:5432/servicehub`, usuário `servicehub` e senha `secret`. É possível sobrescrever `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` por variáveis de ambiente.

O Flyway executa as migrations automaticamente ao iniciar. O Hibernate apenas valida o schema (`ddl-auto=validate`).

## Swagger

Com a aplicação ativa, abra [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html). O contrato JSON está em `/v3/api-docs`.

## Endpoints

| Método | URI | Descrição |
|---|---|---|
| GET | `/api/v1/users` | Lista usuários |
| GET | `/api/v1/users/{id}` | Busca usuário |
| POST | `/api/v1/users` | Cria usuário |
| PUT/PATCH | `/api/v1/users/{id}` | Atualiza usuário |
| DELETE | `/api/v1/users/{id}` | Exclui usuário |
| GET | `/api/v1/services` | Lista serviços |
| GET | `/api/v1/services/{id}` | Busca serviço |
| POST | `/api/v1/services` | Cria serviço |
| PUT/PATCH | `/api/v1/services/{id}` | Atualiza serviço |
| DELETE | `/api/v1/services/{id}` | Exclui serviço |

### Exemplo de criação

```json
POST /api/v1/users
{
  "fullName": "Ana Souza",
  "email": "ana.souza@email.com",
  "password": "senha123",
  "phone": "(11) 99999-9999",
  "active": true
}
```

Para criar um serviço, use o `id` retornado como `providerId`:

```json
POST /api/v1/services
{
  "title": "Instalação de ventilador de teto",
  "description": "Instalação residencial segura",
  "price": 180.00,
  "category": "Elétrica",
  "providerId": 1,
  "active": true
}
```

## Testes

```bash
mvn test
```

Os testes verificam criação, conflito de e-mail, consulta, exclusão, recurso inexistente e retorno `400 Bad Request` para uma criação inválida.
