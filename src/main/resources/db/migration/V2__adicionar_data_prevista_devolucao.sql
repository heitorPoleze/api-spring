ALTER TABLE emprestimos ADD COLUMN data_prevista_devolucao DATE;

UPDATE emprestimos e
SET data_prevista_devolucao = e.data_emprestimo + CASE
        WHEN (SELECT l.tipo_pessoa FROM leitores l WHERE l.id = e.leitor_id_fk) = 'PROFESSOR' THEN INTERVAL '14' DAY
        ELSE INTERVAL '7' DAY
    END
WHERE e.data_emprestimo IS NOT NULL;
