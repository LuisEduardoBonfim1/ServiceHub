# ADR-0002 - JWT e autorização por propriedade

**Status:** aceito

## Contexto

Prestadores, clientes e administradores possuem ações diferentes. Um identificador enviado pelo cliente não pode definir o dono de um recurso.

## Decisão

Usar JWT stateless, BCrypt para senha e validar o usuário ativo no banco a cada requisição. Serviços recebem o prestador pelo token; ordens e avaliações conferem seus participantes no service.

## Consequências

Evita mass assignment e BOLA/IDOR. A consulta ao usuário em cada requisição adiciona uma leitura pequena ao banco, em troca de permitir revogar tokens de usuários desativados.
