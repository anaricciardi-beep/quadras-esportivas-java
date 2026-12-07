
package br.edu.ifsul.quadras.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifsul.quadras.cliente.Cliente;
import br.edu.ifsul.quadras.cliente.ClienteRepository;
import br.edu.ifsul.quadras.cliente.DadosAlterarCliente;
import br.edu.ifsul.quadras.cliente.DadosCadastroCliente;
import br.edu.ifsul.quadras.cliente.DadosListagemCliente;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("cliente")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // Cadastrar cliente
    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroCliente dados) {
        Cliente cliente = new Cliente(dados);
        this.repository.save(cliente);
    }

    // Listar clientes
    @GetMapping
    public Page<DadosListagemCliente> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao).map(DadosListagemCliente::new);
    }

    // Alterar cliente
    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlterarCliente dados) {
        Cliente cliente = this.repository.getReferenceById(dados.id());
        cliente.atualiza(dados);
    }

    // Deletar cliente
    @DeleteMapping("/{id}")
    @Transactional
    public void deletar(@PathVariable Integer id) {
        Cliente cliente = this.repository.getReferenceById(id);
        this.repository.delete(cliente);
    }
}
