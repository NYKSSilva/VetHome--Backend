package br.com.vetesshoppers.VetHome.endereco;


public record DadosListagemEndereco(
        Long id,
        String apelido,
        String cep,
        String logradouro,
        String complemento,
        String bairro,
        String cidade,
        String numero
) {
    public  DadosListagemEndereco(Endereco endereco){
        this(endereco.getId(), endereco.getApelido(), endereco.getCep(), endereco.getLogradouro(),
                endereco.getComplemento(), endereco.getBairro(), endereco.getCidade(), endereco.getNumero());
    }
}

