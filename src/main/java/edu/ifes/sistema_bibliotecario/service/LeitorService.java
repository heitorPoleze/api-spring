package edu.ifes.sistema_bibliotecario.service;

import edu.ifes.sistema_bibliotecario.domain.Leitor;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorMapper;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorRequestDTO;
import edu.ifes.sistema_bibliotecario.exception.NaoEncontradoException;
import edu.ifes.sistema_bibliotecario.exception.RegraDeNegocioVioladaException;
import edu.ifes.sistema_bibliotecario.repository.LeitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LeitorService {
    private final LeitorRepository leitorRepository;
    private final LeitorMapper leitorMapper;

    @Transactional
    public Leitor save(LeitorRequestDTO dto) {
        if (this.leitorRepository.existsByEmail(dto.email())) {
            throw new RegraDeNegocioVioladaException("E-mail já cadastrado.");
        }

        return this.leitorRepository.save(this.leitorMapper.fromRequest(dto));
    }

    @Transactional(readOnly = true)
    public Page<Leitor> findByFiltros(LeitorFiltrosDTO filtros, Pageable pageable) {
        return this.leitorRepository.findAll(filtros.toEspecificacao(), pageable);
    }

    @Transactional(readOnly = true)
    public Leitor findById(long id) {
        return this.leitorRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Leitor não encontrado."));
    }

    @Transactional
    public Leitor update(long id, LeitorRequestDTO dto) {
        Leitor leitor = this.findById(id);

        if (this.leitorRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new RegraDeNegocioVioladaException("E-mail já cadastrado.");
        }

        leitor.setNome(dto.nome());
        leitor.setEmail(dto.email());
        leitor.setTipoPessoa(dto.tipoPessoa());
        leitor.setEndereco(this.leitorMapper.toEndereco(dto.endereco()));

        return leitor;
    }

    @Transactional
    public void deleteById(long id) {
        if (!this.leitorRepository.existsById(id)) {
            throw new NaoEncontradoException("Leitor não encontrado.");
        }
        if (this.leitorRepository.possuiEmprestimoAtivo(id)) {
            throw new RegraDeNegocioVioladaException("Leitor não pode ser excluído pois está com empréstimos ativos.");
        }

        this.leitorRepository.deleteEmprestimosDevolvidos(id);
        this.leitorRepository.deleteById(id);
    }
}
