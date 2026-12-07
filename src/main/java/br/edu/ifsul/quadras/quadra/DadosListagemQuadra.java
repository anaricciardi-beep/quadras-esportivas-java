
package br.edu.ifsul.quadras.quadra;

import java.math.BigDecimal;

public record DadosListagemQuadra(
        Integer id,
        String nome,
        String modalidade,
        BigDecimal valorHora
) {

    public DadosListagemQuadra(Quadra quadra) {
        this(
            quadra.getId(),
            quadra.getNome(),
            quadra.getModalidade(),
            quadra.getValorHora()
        );
    }
}
