package edu.ifes.sistema_bibliotecario.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class Endereco {

    private String logradouro;

    private String cidade;

    @Column(length = 2, columnDefinition = "CHAR(2)", nullable = false)
    private String UF;

    @Column(length = 8, columnDefinition = "CHAR(8)", nullable = false)
    private String CEP;
}
