package edu.ifes.sistema_bibliotecario.dto.livro;

import edu.ifes.sistema_bibliotecario.dto.autor.AutorResponseDTO;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaResponseDTO;

import java.util.List;

public record LivroResponseDTO(
        long id,
        String titulo,
        String isbn,
        Integer anoPublicacao,
        Integer quantidadeTotal,
        Integer quantidadeDisponivel,
        CategoriaResponseDTO categoria,
        List<AutorResponseDTO> autores
) {
}
