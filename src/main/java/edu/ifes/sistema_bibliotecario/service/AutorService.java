package edu.ifes.sistema_bibliotecario.service;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorMapper;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorRequestDTO;
import edu.ifes.sistema_bibliotecario.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AutorService {
    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    @Transactional
    public Autor save(AutorRequestDTO dto) {
        return this.autorRepository.save(this.autorMapper.fromRequest(dto));
    }

    @Transactional(readOnly = true)
    public Page<Autor> findByFiltros(AutorFiltrosDTO filtros, Pageable pageable) {
        return this.autorRepository.findAll(filtros.toSpecification(), pageable);
    }
}
