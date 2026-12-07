# Diagnóstico operacional

## API não responde

1. Rode `docker compose ps`: os serviços `api` e `postgres` devem estar `healthy`.
2. Consulte `http://localhost:8090/api/v1/info`; o campo `status` deve ser `OK`.
3. Consulte `http://localhost:8090/actuator/health`; o status deve ser `UP`.
4. Consulte `docker compose logs api` e use o valor de `X-Request-Id` da resposta para localizar a requisição.

## Bancada falha

- Confirme que a URL é `http://localhost:8090`.
- A origem permitida é `http://localhost:5173`.
- Leia a requisição e a resposta anexadas ao passo vermelho; erros de contrato usam `application/problem+json`.

## Dados persistentes

`docker compose down` preserva o volume do PostgreSQL. Use `docker compose down -v` apenas quando quiser apagar deliberadamente a base local.
