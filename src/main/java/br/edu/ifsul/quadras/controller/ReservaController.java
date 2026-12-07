
package br.edu.ifsul.quadras.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.edu.ifsul.quadras.reserva.DadosAlterarReserva;
import br.edu.ifsul.quadras.reserva.DadosCadastroReserva;
import br.edu.ifsul.quadras.reserva.DadosListagemReserva;
import br.edu.ifsul.quadras.reserva.Reserva;
import br.edu.ifsul.quadras.reserva.ReservaRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("reserva")
public class ReservaController {

    @Autowired
    private ReservaRepository repository;

    // Cadastrar reserva
    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroReserva dados) {

        if (!dados.dataHoraFim().isAfter(dados.dataHoraInicio())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Horario final invalido"
            );
        }

        Reserva reserva = new Reserva(dados);
        this.repository.save(reserva);
    }

    // Listar reservas
    @GetMapping
    public Page<DadosListagemReserva> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao)
                .map(DadosListagemReserva::new);
    }

    // Alterar reserva
    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlterarReserva dados) {

        if (!dados.dataHoraFim().isAfter(dados.dataHoraInicio())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Horario final invalido"
            );
        }

        Reserva reserva = this.repository.getReferenceById(dados.id());
        reserva.atualiza(dados);
    }

    // Deletar reserva
    @DeleteMapping("/{id}")
    @Transactional
    public void deletar(@PathVariable Integer id) {
        Reserva reserva = this.repository.getReferenceById(id);
        this.repository.delete(reserva);
    }
}
