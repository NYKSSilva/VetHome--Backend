package br.com.vetesshoppers.VetHome.endereco;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosAtualizarEndereco(

        Long id,
        @Size(min= 8, max= 8)
        String cep,
        String logradouro,
        String complemento,
        String bairro,
        String cidade,
        @Pattern(regexp = "\\d{1,9}", message = "deve conter apenas números (até 9 dígitos)")
        String numero,
        @Size(max = 20)
        String apelido
) {
}
