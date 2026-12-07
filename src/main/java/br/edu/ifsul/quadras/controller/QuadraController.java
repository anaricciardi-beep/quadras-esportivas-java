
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

import br.edu.ifsul.quadras.quadra.Quadra;
import br.edu.ifsul.quadras.quadra.QuadraRepository;
import br.edu.ifsul.quadras.quadra.DadosAlterarQuadra;
import br.edu.ifsul.quadras.quadra.DadosCadastroQuadra;
import br.edu.ifsul.quadras.quadra.DadosListagemQuadra;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("quadra")
public class QuadraController {

    @Autowired
    private QuadraRepository repository;

    // Cadastrar quadra
    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroQuadra dados) {
        Quadra quadra = new Quadra(dados);
        this.repository.save(quadra);
    }

    // Listar quadras
    @GetMapping
    public Page<DadosListagemQuadra> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao)
                .map(DadosListagemQuadra::new);
    }

    // Alterar quadra
    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlterarQuadra dados) {
        Quadra quadra = this.repository.getReferenceById(dados.id());
        quadra.atualiza(dados);
    }

    // Deletar quadra
    @DeleteMapping("/{id}")
    @Transactional
    public void deletar(@PathVariable Integer id) {
        Quadra quadra = this.repository.getReferenceById(id);
        this.repository.delete(quadra);
    }
}
