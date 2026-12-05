package edu.ifes.sistema_bibliotecario.dto.relatorio;

public record LivroRankingDTO(
        Long livroId,
        String titulo,
        Long qtdVezesEmprestado
) {}

