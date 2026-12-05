package edu.ifes.sistema_bibliotecario.dto.livro;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import edu.ifes.sistema_bibliotecario.domain.AutorLivro;
import edu.ifes.sistema_bibliotecario.domain.Categoria;
import edu.ifes.sistema_bibliotecario.domain.Livro;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorMapper;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LivroMapper {
    private final CategoriaMapper categoriaMapper;
    private final AutorMapper autorMapper;

    public Livro fromRequest(LivroRequestDTO dto, Categoria categoria, List<Autor> autores) {
        Livro livro = Livro.builder()
                .titulo(dto.titulo())
                .isbn(dto.isbn())
                .anoPublicacao(dto.anoPublicacao())
                .quantidadeTotal(dto.quantidadeTotal())
                .quantidadeDisponivel(dto.quantidadeTotal())
                .categoria(categoria)
                .build();

        autores.forEach(autor -> livro.getAutores().add(toAutorLivro(autor, livro)));
        return livro;
    }

    public AutorLivro toAutorLivro(Autor autor, Livro livro) {
        return AutorLivro.builder()
                .autor(autor)
                .livro(livro)
                .build();
    }

    public LivroResponseDTO toResponse(Livro livro) {
        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getQuantidadeTotal(),
                livro.getQuantidadeDisponivel(),
                this.categoriaMapper.toResponse(livro.getCategoria()),
                livro.getAutores().stream()
                        .map(AutorLivro::getAutor)
                        .sorted(Comparator.comparing(Autor::getNome))
                        .map(this.autorMapper::toResponse)
                        .toList()
        );
    }

    public LivroResumoDTO toResumo(Livro livro){
        return new LivroResumoDTO(
                livro.getId(),
                livro.getTitulo()
        );
    }
}
