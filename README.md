# ServiceHub API

API acadêmica para uma plataforma de contratação de serviços. Ela demonstra arquitetura em camadas, persistência PostgreSQL, migrations com Flyway, validação, segurança stateless com JWT, GraphQL, testes e documentação OpenAPI.

## Tecnologias

- Java 21, Spring Boot 3.4, Maven
- Spring Web, Spring Data JPA, Bean Validation e Spring Security
- PostgreSQL e Flyway
- JWT (JJWT) com BCrypt e Spring for GraphQL
- Springdoc OpenAPI / Swagger UI
- Docker Compose

## Segurança

- Senhas são armazenadas somente como hash BCrypt e nunca retornam nas respostas.
- `POST /api/v1/users` e `POST /api/v1/auth/login` são públicos; escritas em serviços exigem Bearer JWT.
- Usuários só leem, alteram ou excluem o próprio perfil; prestadores só alteram/excluem seus próprios serviços (proteção contra BOLA/IDOR).
- JWT é stateless, validado a cada requisição e tem expiração configurável.
- DTOs validam dados, a camada de serviço normaliza textos/e-mails e erros não incluem stack trace.
- A listagem REST de serviços é paginada, com limite de tamanho configurável.

Não há papéis artificiais: esta etapa pede autorização por dono do recurso.

## Modelo e relacionamento

- `users`: usuários, que podem atuar como prestadores ou clientes.
- `services`: cada serviço pertence a um prestador (`services.provider_id -> users.id`).
- `service_requests`: relaciona um serviço a um cliente (`service_id -> services.id`, `client_id -> users.id`) e possui status controlado.
- `reviews`: uma avaliação por solicitação, feita por um usuário (`request_id -> service_requests.id`, `reviewer_id -> users.id`).

As entidades e as migrations das quatro tabelas estão prontas. `V5__Add_service_provider_index.sql` cria o índice `idx_services_provider_id` para a busca dos serviços de um prestador. O CRUD REST desta entrega é o dos recursos `users` e `services`.

## Executar com Docker

Pré-requisito: Docker Desktop com Docker Compose. Copie o arquivo de exemplo, defina uma senha local e gere uma chave JWT Base64 com pelo menos 32 bytes (`openssl rand -base64 48`).

```bash
docker compose up -d --build
```

O Compose sobe PostgreSQL e API, mantém os dados no volume `servicehub_data`, usa uma rede bridge dedicada e só inicia a API após o `pg_isready` do banco. Ele possui valores locais de desenvolvimento e sobe a partir de um clone limpo, sem exigir `.env`. Use `docker compose down` para parar preservando dados. `docker compose down -v` também remove os dados locais.

## Executar fora do Docker

Pré-requisitos: Java 21, Maven e PostgreSQL. Exporte `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` e `JWT_SECRET`; `JWT_EXPIRATION_MINUTES` e `MAX_PAGE_SIZE` são opcionais.

```bash
mvn spring-boot:run
```

O Flyway executa as migrations automaticamente ao iniciar. O Hibernate apenas valida o schema (`ddl-auto=validate`).

## Swagger

Com a aplicação ativa via Docker, abra [http://localhost:8090/docs](http://localhost:8090/docs). O contrato JSON está em `/v3/api-docs`.

O esquema `bearerAuth` está disponível no Swagger para informar o JWT.

## GraphQL

A alternativa da Aula 09 escolhida foi GraphQL, pois ela reaproveita a camada de serviço. O endpoint é `POST /graphql` e o explorador GraphiQL fica em `http://localhost:8080/graphiql`. Ambos requerem o mesmo Bearer JWT.

```graphql
query {
  servicesByProvider(providerId: 1) {
    id
    title
    category
    price
  }
}
```

## Índice e EXPLAIN

O roteiro [explain-services-by-provider.sql](docs/explain-services-by-provider.sql) executa `EXPLAIN (ANALYZE, BUFFERS)` para a consulta por `provider_id`. Execute-o após inserir dados representativos. Em tabelas pequenas, o PostgreSQL pode escolher corretamente `Seq Scan`; compare custo, buffers e tempo antes de afirmar melhora de desempenho.

## Endpoints

| Método | URI | Descrição |
|---|---|---|
| POST | `/api/v1/users` | Público: cria usuário |
| POST | `/api/v1/auth/login` | Público: retorna JWT |
| GET | `/api/v1/users` | Autenticado: próprio perfil |
| GET/PUT/PATCH/DELETE | `/api/v1/users/{id}` | Autenticado: somente o dono |
| GET | `/api/v1/services?page=0&size=20` | Público: lista paginada |
| GET | `/api/v1/services/{id}` | Busca serviço |
| POST | `/api/v1/services` | Autenticado: cria serviço próprio |
| PUT/PATCH/DELETE | `/api/v1/services/{id}` | Autenticado: somente o prestador dono |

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

Faça login e use o `accessToken` retornado como `Authorization: Bearer <accessToken>` antes de criar ou alterar um serviço. O `providerId` precisa ser o id do usuário autenticado:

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

## Bancada, CI e observabilidade

Para a bancada oficial, informe `http://localhost:8090` como URL da API. `GET /api/v1/info` retorna `status: "OK"`; `GET /actuator/health` retorna `UP`. A API aceita a origem `http://localhost:5173` e todas as respostas carregam `X-Request-Id` para localizar uma chamada nos logs.

O workflow em `.github/workflows/ci.yml` executa testes e o build Docker a cada push e pull request em `main`. O Actuator expõe health, info, metrics e Prometheus; health/info são públicos e as métricas exigem ADMIN.

As decisões técnicas estão em `docs/adr/` e o guia de diagnóstico está em `docs/diagnostico.md`.

### Política de depreciação

A versão atual é `/api/v1`. Uma mudança incompatível deve criar `/api/v2`, anunciar a migração, manter as duas versões pelo prazo publicado e então emitir `Deprecation` e `Sunset` antes de remover a v1.

```bash
mvn test
```

Os testes verificam criação de usuário com BCrypt, conflito de e-mail, consulta, exclusão, recurso inexistente e retorno `400 Bad Request` para entrada inválida. Também cobrem login válido, senha incorreta, usuário inativo, geração/expiração de JWT, `401` em escrita sem token e uma consulta GraphQL.
