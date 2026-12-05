package edu.ifes.sistema_bibliotecario.dto.leitor;

import edu.ifes.sistema_bibliotecario.domain.Endereco;
import edu.ifes.sistema_bibliotecario.domain.Leitor;
import org.springframework.stereotype.Component;

@Component
public class LeitorMapper {
    public Leitor fromRequest(LeitorRequestDTO dto) {
        return Leitor.builder()
                .nome(dto.nome())
                .email(dto.email())
                .tipoPessoa(dto.tipoPessoa())
                .endereco(this.toEndereco(dto.endereco()))
                .build();
    }

    public Endereco toEndereco(EnderecoDTO dto) {
        return new Endereco(dto.logradouro(), dto.cidade(), dto.uf(), dto.cep());
    }

    public EnderecoDTO toEnderecoDTO(Endereco endereco) {
        if (endereco == null) return null;
        return new EnderecoDTO(endereco.getLogradouro(), endereco.getCidade(), endereco.getUF(), endereco.getCEP());
    }

    public LeitorResponseDTO toResponse(Leitor leitor) {
        return new LeitorResponseDTO(
                leitor.getId(),
                leitor.getNome(),
                leitor.getEmail(),
                leitor.getTipoPessoa(),
                this.toEnderecoDTO(leitor.getEndereco())
        );
    }

    public LeitorResumoDTO toResumo(Leitor leitor){
        return new LeitorResumoDTO(
                leitor.getId(),
                leitor.getNome()
        );
    }
}
