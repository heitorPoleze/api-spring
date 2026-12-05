-- Dados iniciais para testes manuais da API.
-- Os IDs não são informados (identity gerado pelo banco); os relacionamentos
-- são resolvidos por subconsulta nas chaves naturais (nome, isbn, email).

-- Categorias
INSERT INTO categorias (nome, descricao) VALUES
    ('Romance',          'Obras de ficção em prosa'),
    ('Ficção Científica', 'Narrativas especulativas baseadas em ciência e tecnologia'),
    ('Tecnologia',       'Livros técnicos de computação e engenharia de software');

-- Autores
INSERT INTO autores (nome, nacionalidade) VALUES
    ('Machado de Assis', 'Brasileira'),
    ('Clarice Lispector', 'Brasileira'),
    ('Isaac Asimov',     'Americana'),
    ('Robert C. Martin', 'Americana');

-- Livros (quantidade_disponivel já desconta os empréstimos ativos abaixo)
INSERT INTO livros (titulo, isbn, ano_publicacao, quantidade_total, quantidade_disponivel, version, criado_em, categoria_id_fk) VALUES
    ('Dom Casmurro',          '9788535914849', 1899, 5, 4, 0, CURRENT_TIMESTAMP, (SELECT id FROM categorias WHERE nome = 'Romance')),
    ('Memórias Póstumas de Brás Cubas', '9788535910667', 1881, 3, 3, 0, CURRENT_TIMESTAMP, (SELECT id FROM categorias WHERE nome = 'Romance')),
    ('A Hora da Estrela',     '9788532508126', 1977, 2, 2, 0, CURRENT_TIMESTAMP, (SELECT id FROM categorias WHERE nome = 'Romance')),
    ('Eu, Robô',              '9788576572008', 1950, 4, 4, 0, CURRENT_TIMESTAMP, (SELECT id FROM categorias WHERE nome = 'Ficção Científica')),
    ('Fundação',              '9788576570660', 1951, 1, 0, 0, CURRENT_TIMESTAMP, (SELECT id FROM categorias WHERE nome = 'Ficção Científica')),
    ('Código Limpo',          '9788576082675', 2008, 6, 6, 0, CURRENT_TIMESTAMP, (SELECT id FROM categorias WHERE nome = 'Tecnologia'));

-- Autores x Livros
INSERT INTO autores_livros (autor_id_fk, livro_id_fk) VALUES
    ((SELECT id FROM autores WHERE nome = 'Machado de Assis'),  (SELECT id FROM livros WHERE isbn = '9788535914849')),
    ((SELECT id FROM autores WHERE nome = 'Machado de Assis'),  (SELECT id FROM livros WHERE isbn = '9788535910667')),
    ((SELECT id FROM autores WHERE nome = 'Clarice Lispector'), (SELECT id FROM livros WHERE isbn = '9788532508126')),
    ((SELECT id FROM autores WHERE nome = 'Isaac Asimov'),      (SELECT id FROM livros WHERE isbn = '9788576572008')),
    ((SELECT id FROM autores WHERE nome = 'Isaac Asimov'),      (SELECT id FROM livros WHERE isbn = '9788576570660')),
    ((SELECT id FROM autores WHERE nome = 'Robert C. Martin'),  (SELECT id FROM livros WHERE isbn = '9788576082675'));

-- Leitores
INSERT INTO leitores (nome, email, tipo_pessoa, criado_em, logradouro, cidade, uf, cep) VALUES
    ('Ana Souza',      'ana.souza@aluno.ifes.edu.br',  'ALUNO',     CURRENT_TIMESTAMP, 'Av. Vitória, 1729',         'Vitória',   'ES', '29040780'),
    ('Bruno Lima',     'bruno.lima@aluno.ifes.edu.br', 'ALUNO',     CURRENT_TIMESTAMP, 'Rua Sete de Setembro, 120', 'Serra',     'ES', '29160000'),
    ('Carla Mendes',   'carla.mendes@ifes.edu.br',     'PROFESSOR', CURRENT_TIMESTAMP, 'Rua Barão de Mauá, 30',     'Vitória',   'ES', '29010440'),
    ('Daniel Rocha',   'daniel.rocha@ifes.edu.br',     'PROFESSOR', CURRENT_TIMESTAMP, 'Av. Champagnat, 500',       'Vila Velha', 'ES', '29100010');

-- Empréstimos
INSERT INTO emprestimos (livro_id_fk, leitor_id_fk, data_emprestimo, data_prevista_devolucao, data_devolucao, multa) VALUES
    -- 1) ATIVO e ATRASADO: aluno, prazo de 7 dias vencido em 17/11/2026
    ((SELECT id FROM livros WHERE isbn = '9788576570660'),
     (SELECT id FROM leitores WHERE email = 'ana.souza@aluno.ifes.edu.br'),
     DATE '2026-11-10', DATE '2026-11-17', NULL, 0.00),
    -- 2) DEVOLVIDO COM MULTA: aluno, devolveu 5 dias após o prazo (5 x R$ 1,00)
    ((SELECT id FROM livros WHERE isbn = '9788576572008'),
     (SELECT id FROM leitores WHERE email = 'bruno.lima@aluno.ifes.edu.br'),
     DATE '2026-10-01', DATE '2026-10-08', DATE '2026-10-13', 5.00),
    -- 3) ATIVO no prazo: professor, prazo de 14 dias
    ((SELECT id FROM livros WHERE isbn = '9788535914849'),
     (SELECT id FROM leitores WHERE email = 'carla.mendes@ifes.edu.br'),
     DATE '2026-12-01', DATE '2026-12-15', NULL, 0.00);
