package com.desafio.cadastro_clientes.dto;

import com.desafio.cadastro_clientes.entity.enuns.TipoTelefone;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.*;
import java.util.List;

@Data
public class ClienteRequestDTO {
    @NotBlank(message = "O nome é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    @Pattern(regexp = "^[a-zA-Z0-9 ]+$", message = "O nome permite apenas letras, números e espaços.")
    private String nome;

    @NotBlank(message = "O CPF é obrigatório.")
    @Pattern(regexp = "(\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2})|\\d{11}", message = "CPF inválido ou em formato incorreto.")
    private String cpf;

    @NotBlank(message = "O CEP é obrigatório.")
    private String cep;

    private String logradouro;
    private String bairro;
    private String cidade;
    private String uf;
    private String complemento;

    @NotEmpty(message = "Pelo menos um e-mail deve ser cadastrado.")
    private List<@Email(message = "Insira um formato de e-mail válido.") String> emails;

    @NotEmpty(message = "Pelo menos um telefone deve ser cadastrado.")
    @Valid
    private List<TelefoneRequestDTO> telefones;

    @Data
    public static class TelefoneRequestDTO {
        @NotNull(message = "O tipo de telefone é obrigatório (RESIDENCIAL, COMERCIAL ou CELULAR).")
        private TipoTelefone tipo;

        @NotBlank(message = "O número do telefone é obrigatório.")
        @Pattern(regexp = "^\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}$", message = "Formato de telefone inválido. Use um formato válido com DDD.")
        private String numero;
    }
}
