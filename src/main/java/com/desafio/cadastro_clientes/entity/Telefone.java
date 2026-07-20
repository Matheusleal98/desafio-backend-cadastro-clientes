package com.desafio.cadastro_clientes.entity;

import com.desafio.cadastro_clientes.entity.enuns.TipoTelefone;
import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name = "TELEFONES")
public class Telefone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoTelefone tipo;

    private String numero;
}
