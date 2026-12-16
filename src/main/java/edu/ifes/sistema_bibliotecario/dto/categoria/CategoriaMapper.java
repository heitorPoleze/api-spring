package edu.ifes.sistema_bibliotecario.dto.categoria;

import edu.ifes.sistema_bibliotecario.domain.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {
    public Categoria fromRequest(CategoriaRequestDTO dto) {
        return Categoria.builder()
                .nome(dto.nome())
                .descricao(dto.descricao())
                .build();
    }

    public CategoriaResponseDTO toResponse(Categoria categoria) {
        return new CategoriaResponseDTO(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }
}
