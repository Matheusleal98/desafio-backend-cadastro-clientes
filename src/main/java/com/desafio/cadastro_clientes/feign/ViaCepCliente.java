package com.desafio.cadastro_clientes.feign;

import com.desafio.cadastro_clientes.dto.ViaCepResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepCliente {

    @GetMapping("/{cep}/json/")
    ViaCepResponseDTO buscarEnderecoPorCep(@PathVariable("cep") String cep);
}
