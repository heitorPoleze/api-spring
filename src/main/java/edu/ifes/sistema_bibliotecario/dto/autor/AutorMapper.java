package edu.ifes.sistema_bibliotecario.dto.autor;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import org.springframework.stereotype.Component;

@Component
public class AutorMapper {
    public Autor fromRequest(AutorRequestDTO dto) {
        return Autor.builder()
                .nome(dto.nome())
                .nacionalidade(dto.nacionalidade())
                .build();
    }

    public AutorResponseDTO toResponse(Autor autor) {
        return new AutorResponseDTO(
                autor.getId(),
                autor.getNome(),
                autor.getNacionalidade()
        );
    }
}
