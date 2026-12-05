package edu.ifes.sistema_bibliotecario.service;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import edu.ifes.sistema_bibliotecario.domain.Categoria;
import edu.ifes.sistema_bibliotecario.domain.Livro;
import edu.ifes.sistema_bibliotecario.dto.livro.LivroFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.livro.LivroMapper;
import edu.ifes.sistema_bibliotecario.dto.livro.LivroRequestDTO;
import edu.ifes.sistema_bibliotecario.exception.NaoEncontradoException;
import edu.ifes.sistema_bibliotecario.exception.RegraDeNegocioVioladaException;
import edu.ifes.sistema_bibliotecario.repository.AutorRepository;
import edu.ifes.sistema_bibliotecario.repository.CategoriaRepository;
import edu.ifes.sistema_bibliotecario.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivroService {
    private final LivroRepository livroRepository;
    private final CategoriaRepository categoriaRepository;
    private final AutorRepository autorRepository;
    private final LivroMapper livroMapper;

    @Transactional
    public Livro save(LivroRequestDTO dto) {
        if (this.livroRepository.existsByIsbn(dto.isbn())) {
            throw new RegraDeNegocioVioladaException("ISBN já cadastrado.");
        }

        Categoria categoria = this.buscarCategoria(dto.categoriaId());
        List<Autor> autores = this.buscarAutores(dto.autoresIds());

        return this.livroRepository.save(this.livroMapper.fromRequest(dto, categoria, autores));
    }

    @Transactional(readOnly = true)
    public Page<Livro> findByFiltros(LivroFiltrosDTO filtros, Pageable pageable) {
        return this.livroRepository.findAll(filtros.toEspecificacao(), pageable);
    }

    @Transactional(readOnly = true)
    public Livro findById(long id) {
        return this.livroRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Livro não encontrado."));
    }

    @Transactional
    public Livro update(long id, LivroRequestDTO dto) {
        Livro livro = this.findById(id);

        if (this.livroRepository.existsByIsbnAndIdNot(dto.isbn(), id)) {
            throw new RegraDeNegocioVioladaException("ISBN já cadastrado.");
        }

        int emprestados = livro.getQuantidadeTotal() - livro.getQuantidadeDisponivel();
        if (dto.quantidadeTotal() < emprestados) {
            throw new RegraDeNegocioVioladaException(
                    "Quantidade total não pode ser menor que a quantidade de exemplares emprestados (" + emprestados + ").");
        }

        Categoria categoria = this.buscarCategoria(dto.categoriaId());
        List<Autor> autores = this.buscarAutores(dto.autoresIds());

        livro.setTitulo(dto.titulo());
        livro.setIsbn(dto.isbn());
        livro.setAnoPublicacao(dto.anoPublicacao());
        livro.setQuantidadeTotal(dto.quantidadeTotal());
        livro.setQuantidadeDisponivel(dto.quantidadeTotal() - emprestados);
        livro.setCategoria(categoria);
        this.sincronizarAutores(livro, autores);

        return livro;
    }

    @Transactional
    public void diminuirQtdDisponivel(Livro livro) {
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);
        this.livroRepository.save(livro);
    }

    @Transactional
    public void aumentarQtdDisponivel(Livro livro) {
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);
        this.livroRepository.save(livro);
    }

    @Transactional
    public void deleteById(long id) {
        Livro livro = this.findById(id);

        if (this.livroRepository.possuiEmprestimoAtivo(id)) {
            throw new RegraDeNegocioVioladaException("Livro não pode ser excluído pois está com empréstimos ativos.");
        }

        this.livroRepository.deleteEmprestimosDevolvidos(id);
        this.livroRepository.delete(livro);
    }

    private Categoria buscarCategoria(Long categoriaId) {
        return this.categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new NaoEncontradoException("Categoria não encontrada."));
    }

    private List<Autor> buscarAutores(Set<Long> autoresIds) {
        List<Autor> autores = this.autorRepository.findAllById(autoresIds);

        if (autores.size() != autoresIds.size()) {
            Set<Long> encontrados = autores.stream().map(Autor::getId).collect(Collectors.toSet());
            Set<Long> faltantes = new HashSet<>(autoresIds);
            faltantes.removeAll(encontrados);
            throw new NaoEncontradoException("Autor(es) não encontrado(s): " + faltantes + ".");
        }
        return autores;
    }

    private void sincronizarAutores(Livro livro, List<Autor> autores) {
        Set<Long> novosIds = autores.stream().map(Autor::getId).collect(Collectors.toSet());
        livro.getAutores().removeIf(autorLivro -> !novosIds.contains(autorLivro.getAutor().getId()));

        Set<Long> atuaisIds = livro.getAutores().stream()
                .map(autorLivro -> autorLivro.getAutor().getId())
                .collect(Collectors.toSet());

        autores.stream()
                .filter(autor -> !atuaisIds.contains(autor.getId()))
                .forEach(autor -> livro.getAutores().add(this.livroMapper.toAutorLivro(autor, livro)));
    }
}
