package edu.ifes.sistema_bibliotecario.controller;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorMapper;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorRequestDTO;
import edu.ifes.sistema_bibliotecario.dto.autor.AutorResponseDTO;
import edu.ifes.sistema_bibliotecario.service.AutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;
    private final AutorMapper autorMapper;

    @PostMapping
    public ResponseEntity<AutorResponseDTO> save(@RequestBody @Valid AutorRequestDTO dto) {
        Autor autorSalvo = this.autorService.save(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(autorSalvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(this.autorMapper.toResponse(autorSalvo));
    }

    @GetMapping
    public PagedModel<AutorResponseDTO> findByFiltros(
            AutorFiltrosDTO filtros,
            @PageableDefault(sort = "nome") Pageable pageable
    ) {
        return new PagedModel<>(this.autorService.findByFiltros(filtros, pageable)
                .map(this.autorMapper::toResponse));
    }
}
