
package br.edu.ifsul.quadras.cliente;

public record DadosListagemCliente(Integer id,String nome,String cpf,String email,String telefone) {

    public DadosListagemCliente(Cliente cliente) {
        this(cliente.getId(),cliente.getNome(),cliente.getCpf(),cliente.getEmail(),cliente.getTelefone());
    }
}
