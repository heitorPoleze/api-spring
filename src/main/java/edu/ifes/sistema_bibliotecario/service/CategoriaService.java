package edu.ifes.sistema_bibliotecario.service;

import edu.ifes.sistema_bibliotecario.domain.Categoria;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaMapper;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaRequestDTO;
import edu.ifes.sistema_bibliotecario.exception.NaoEncontradoException;
import edu.ifes.sistema_bibliotecario.exception.RegraDeNegocioVioladaException;
import edu.ifes.sistema_bibliotecario.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Transactional
    public Categoria save(CategoriaRequestDTO dto) {
        if (this.categoriaRepository.existsByNomeIgnoreCase(dto.nome())) {
            throw new RegraDeNegocioVioladaException("Categoria já cadastrada.");
        }
        return this.categoriaRepository.save(this.categoriaMapper.fromRequest(dto));
    }

    @Transactional(readOnly = true)
    public Page<Categoria> findAll(Pageable pageable) {
        return this.categoriaRepository.findAll(pageable);
    }

    @Transactional
    public void deleteById(long id) {
        if (!this.categoriaRepository.existsById(id)) {
            throw new NaoEncontradoException("Categoria não encontrada.");
        }
        if (this.categoriaRepository.possuiLivros(id)) {
            throw new RegraDeNegocioVioladaException("Categoria possui livros vinculados e não pode ser excluída.");
        }
        this.categoriaRepository.deleteById(id);
    }
}
