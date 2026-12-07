
package br.edu.ifsul.quadras.reserva;

import java.time.LocalDateTime;

public record DadosListagemReserva(
        Integer id,
        String nome,
        LocalDateTime dataHoraInicio,
        LocalDateTime dataHoraFim,
        String quadra
) {

    public DadosListagemReserva(Reserva reserva) {
        this(
            reserva.getId(),
            reserva.getNome(),
            reserva.getDataHoraInicio(),
            reserva.getDataHoraFim(),
            reserva.getQuadra()
        );
    }
}
