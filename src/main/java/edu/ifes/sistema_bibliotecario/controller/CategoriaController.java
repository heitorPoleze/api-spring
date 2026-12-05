package edu.ifes.sistema_bibliotecario.controller;

import edu.ifes.sistema_bibliotecario.domain.Categoria;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaMapper;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaRequestDTO;
import edu.ifes.sistema_bibliotecario.dto.categoria.CategoriaResponseDTO;
import edu.ifes.sistema_bibliotecario.service.CategoriaService;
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
@RequestMapping("/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final CategoriaMapper categoriaMapper;

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> save(@RequestBody @Valid CategoriaRequestDTO dto) {
        Categoria categoriaSalva = this.categoriaService.save(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(categoriaSalva.getId())
                .toUri();

        return ResponseEntity.created(location).body(this.categoriaMapper.toResponse(categoriaSalva));
    }

    @GetMapping
    public PagedModel<CategoriaResponseDTO> findAll(@PageableDefault(sort = "nome") Pageable pageable) {
        return new PagedModel<>(this.categoriaService.findAll(pageable)
                .map(this.categoriaMapper::toResponse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        this.categoriaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
