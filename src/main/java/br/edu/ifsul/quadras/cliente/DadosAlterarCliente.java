
package br.edu.ifsul.quadras.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DadosAlterarCliente(

    @NotNull
    Integer id,

    @NotBlank
    String nome,

    @NotBlank
    @Pattern(regexp = "\\d{11}")
    String cpf,

    @NotBlank
    @Email
    String email,

    @NotBlank
    String telefone

) {
}
