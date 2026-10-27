-- Consulta usada pelo método ServiceRepository.findByProviderId.
-- Execute após inserir dados representativos:
EXPLAIN (ANALYZE, BUFFERS)
SELECT id, title, description, price, category, provider_id, is_active, created_at
FROM services
WHERE provider_id = 1;

-- O índice idx_services_provider_id pode aparecer como Index Scan ou Bitmap Index Scan.
-- Em tabelas pequenas, o PostgreSQL pode escolher Seq Scan corretamente; compare custo e
-- tempo antes de afirmar uma melhoria.
