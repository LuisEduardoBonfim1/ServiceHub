# ADR-0003 - ProblemDetail e observabilidade mínima

**Status:** aceito

## Contexto

Clientes e a bancada precisam interpretar erros de forma consistente e encontrar uma requisição no log.

## Decisão

Usar `ProblemDetail` com `application/problem+json`, tipos `urn:servicehub:problem:*`, Actuator/Prometheus e o header `X-Request-Id` em toda resposta.

## Consequências

O contrato de erros é previsível e cada chamada pode ser rastreada. Métricas detalhadas do Actuator permanecem restritas a ADMIN; saúde e info são públicas para Docker e plataforma.
