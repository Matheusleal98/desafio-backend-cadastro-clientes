package com.desafio.cadastro_clientes.dto;

import com.desafio.cadastro_clientes.entity.enuns.TipoTelefone;
import lombok.Data;

import java.util.List;

@Data
public class ClienteResponseDTO {
    private Long id;
    private String nome;
    private String cpf;
    private EnderecoResponseDTO endereco;
    private List<String> emails;
    private List<TelefoneResponseDTO> telefones;

    @Data
    public static class EnderecoResponseDTO {
        private String cep;
        private String logradouro;
        private String bairro;
        private String cidade;
        private String uf;
        private String complemento;
    }

    @Data
    public static class TelefoneResponseDTO {
        private TipoTelefone tipo;
        private String numero;
    }
}
