package edu.ifes.sistema_bibliotecario.controller;

import edu.ifes.sistema_bibliotecario.domain.Leitor;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorMapper;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorRequestDTO;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorResponseDTO;
import edu.ifes.sistema_bibliotecario.service.LeitorService;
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
@RequestMapping("/leitores")
@RequiredArgsConstructor
public class LeitorController {

    private final LeitorService leitorService;
    private final LeitorMapper leitorMapper;

    @PostMapping
    public ResponseEntity<LeitorResponseDTO> save(@RequestBody @Valid LeitorRequestDTO dto) {
        Leitor leitorSalvo = this.leitorService.save(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(leitorSalvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(this.leitorMapper.toResponse(leitorSalvo));
    }

    @GetMapping
    public PagedModel<LeitorResponseDTO> findByFiltros(
            LeitorFiltrosDTO filtros,
            @PageableDefault(sort = "nome") Pageable pageable
    ) {
        return new PagedModel<>(this.leitorService.findByFiltros(filtros, pageable)
                .map(this.leitorMapper::toResponse));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeitorResponseDTO> findById(@PathVariable long id) {
        Leitor leitor = this.leitorService.findById(id);
        return ResponseEntity.ok(this.leitorMapper.toResponse(leitor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeitorResponseDTO> update(
            @PathVariable long id,
            @RequestBody @Valid LeitorRequestDTO dto) {
        Leitor leitorAtualizado = this.leitorService.update(id, dto);
        return ResponseEntity.ok(this.leitorMapper.toResponse(leitorAtualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        this.leitorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
