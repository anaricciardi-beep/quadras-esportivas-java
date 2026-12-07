
package br.edu.ifsul.quadras.quadra;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DadosAlterarQuadra(

    @NotNull
    Integer id,

    @NotBlank
    String nome,

    @NotBlank
    String modalidade,

    @NotNull
    @Positive
    BigDecimal valorHora

) {
}
