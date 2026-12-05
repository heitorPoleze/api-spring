package edu.ifes.sistema_bibliotecario.controller;

import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoMapper;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoRequestDTO;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoResponseDTO;
import edu.ifes.sistema_bibliotecario.service.emprestimo.EmprestimoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/emprestimos")
@RequiredArgsConstructor
public class EmprestimoController {
    private final EmprestimoService emprestimoService;
    private final EmprestimoMapper emprestimoMapper;

    @PostMapping
    public ResponseEntity<EmprestimoResponseDTO> save(@RequestBody @Valid EmprestimoRequestDTO dto) {
        Emprestimo emprestimoSalvo = this.emprestimoService.save(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(emprestimoSalvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(this.emprestimoMapper.toResponse(emprestimoSalvo));
    }

    @GetMapping
    public PagedModel<EmprestimoResponseDTO> findByFiltros(
            EmprestimoFiltrosDTO filtros,
            @PageableDefault(sort = "dataEmprestimo", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return new PagedModel<>(this.emprestimoService.findByFiltros(filtros, pageable)
                .map(this.emprestimoMapper::toResponse));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprestimoResponseDTO> findById(@PathVariable long id) {
        return ResponseEntity.ok(this.emprestimoMapper.toResponse(this.emprestimoService.findById(id)));
    }

    @PostMapping("/{id}/devolucao")
    public ResponseEntity<EmprestimoResponseDTO> devolver(@PathVariable long id) {
        return ResponseEntity.ok(this.emprestimoMapper.toResponse(this.emprestimoService.devolver(id)));
    }

    @GetMapping("/atrasados")
    public PagedModel<EmprestimoResponseDTO> findAtrasados(
            @PageableDefault(sort = "dataPrevistaDevolucao") Pageable pageable
    ) {
        return new PagedModel<>(this.emprestimoService.findAtrasados(pageable)
                .map(this.emprestimoMapper::toResponse));
    }
}
