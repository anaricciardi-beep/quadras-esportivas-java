
package br.edu.ifsul.quadras.reserva;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private String quadra;

    // Cadastrar reserva
    public Reserva(DadosCadastroReserva dados) {
        this.nome = dados.nome();
        this.dataHoraInicio = dados.dataHoraInicio();
        this.dataHoraFim = dados.dataHoraFim();
        this.quadra = dados.quadra();
    }

    // Alterar reserva
    public void atualiza(DadosAlterarReserva dados) {
        this.nome = dados.nome();
        this.dataHoraInicio = dados.dataHoraInicio();
        this.dataHoraFim = dados.dataHoraFim();
        this.quadra = dados.quadra();
    }
}
