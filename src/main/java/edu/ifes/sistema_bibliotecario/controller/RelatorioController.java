package edu.ifes.sistema_bibliotecario.controller;

import edu.ifes.sistema_bibliotecario.dto.relatorio.LivroRankingDTO;
import edu.ifes.sistema_bibliotecario.service.RelatorioRankingLivroEmprestimoService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/relatorios")
@RequiredArgsConstructor
public class RelatorioController {
    private final RelatorioRankingLivroEmprestimoService service;

    @GetMapping("/livros-mais-emprestados")
    public PagedModel<LivroRankingDTO> buscarRankingLivrosMaisEmprestados(
            @PageableDefault(size = 5) Pageable pageable,
            @RequestParam(required = false) @Min(1) @Max(50) Integer limite
    ) {
        Pageable paginacao = Objects.isNull(limite)
                ? pageable
                : PageRequest.of(pageable.getPageNumber(), limite);

        return new PagedModel<>(service.buscarRankingLivrosMaisEmprestados(paginacao));
    }
}
