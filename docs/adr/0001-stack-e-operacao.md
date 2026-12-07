# ADR-0001 - Stack e operação

**Status:** aceito

## Contexto

A API precisa rodar de modo repetível no computador da equipe, no CI e na bancada.

## Decisão

Usar Java 21, Spring Boot, PostgreSQL 16, Flyway e Docker Compose. A API e o banco são iniciados por um único `docker compose up -d --build`.

## Consequências

O ambiente fica reproduzível e o schema é migrado pelo Flyway. Em troca, Docker Desktop é necessário para a execução integrada.
