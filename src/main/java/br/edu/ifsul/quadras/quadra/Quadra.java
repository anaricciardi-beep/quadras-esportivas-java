
package br.edu.ifsul.quadras.quadra;

import java.math.BigDecimal;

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
@Table(name = "quadras")
public class Quadra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;
    private String modalidade;
    private BigDecimal valorHora;

    // Cadastrar quadra
    public Quadra(DadosCadastroQuadra dados) {
        this.nome = dados.nome();
        this.modalidade = dados.modalidade();
        this.valorHora = dados.valorHora();
    }

    // Alterar quadra
    public void atualiza(DadosAlterarQuadra dados) {
        this.nome = dados.nome();
        this.modalidade = dados.modalidade();
        this.valorHora = dados.valorHora();
    }
}
