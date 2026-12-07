
package br.edu.ifsul.quadras.reserva;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosAlterarReserva(

    @NotNull
    Integer id,

    @NotBlank
    String nome,

    @NotNull
    LocalDateTime dataHoraInicio,

    @NotNull
    LocalDateTime dataHoraFim,

    @NotBlank
    String quadra

) {
}
