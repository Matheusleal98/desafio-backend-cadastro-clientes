package com.desafio.cadastro_clientes.service;

import com.desafio.cadastro_clientes.dto.ClienteRequestDTO;
import com.desafio.cadastro_clientes.dto.ClienteResponseDTO;
import com.desafio.cadastro_clientes.dto.ViaCepResponseDTO;
import com.desafio.cadastro_clientes.entity.Cliente;
import com.desafio.cadastro_clientes.entity.Endereco;
import com.desafio.cadastro_clientes.entity.Telefone;
import com.desafio.cadastro_clientes.entity.enuns.TipoTelefone;
import com.desafio.cadastro_clientes.feign.ViaCepCliente;
import com.desafio.cadastro_clientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ViaCepCliente viaCepCliente;

    public ClienteResponseDTO salvar(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf().replaceAll("\\D", ""));
        cliente.setEmails(dto.getEmails());

        List<Telefone> telefones = dto.getTelefones().stream().map(telDto -> {
            Telefone t = new Telefone();
            t.setTipo(telDto.getTipo());
            t.setNumero(telDto.getNumero().replaceAll("\\D", ""));
            return t;
        }).collect(Collectors.toList());

        cliente.setTelefones(telefones);

        String cepLimpo = dto.getCep().replaceAll("\\D", "");
        Endereco endereco = new Endereco();
        endereco.setCep(cepLimpo);

        if (dto.getLogradouro() == null || dto.getLogradouro().isEmpty()) {
            ViaCepResponseDTO viaCep = viaCepCliente.buscarEnderecoPorCep(cepLimpo);
            endereco.setLogradouro(viaCep.getLogradouro());
            endereco.setBairro(viaCep.getBairro());
            endereco.setCidade(viaCep.getCidade());
            endereco.setUf(viaCep.getUf());
        } else {
            endereco.setLogradouro(dto.getLogradouro());
            endereco.setBairro(dto.getBairro());
            endereco.setCidade(dto.getCidade());
            endereco.setUf(dto.getUf());
        }
        endereco.setComplemento(dto.getComplemento());
        cliente.setEndereco(endereco);

        Cliente salvo = clienteRepository.save(cliente);
        return converterParaResponseDTO(salvo);
    }

    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::converterParaResponseDTO)
                .collect(Collectors.toList());
    }

    private ClienteResponseDTO converterParaResponseDTO(Cliente cliente) {
        ClienteResponseDTO response = new ClienteResponseDTO();
        response.setId(cliente.getId());
        response.setNome(cliente.getNome());
        response.setCpf(formatarCpf(cliente.getCpf()));
        response.setEmails(cliente.getEmails());

        List<ClienteResponseDTO.TelefoneResponseDTO> telefonesDTO = cliente.getTelefones().stream().map(t -> {
            ClienteResponseDTO.TelefoneResponseDTO tDto = new ClienteResponseDTO.TelefoneResponseDTO();
            tDto.setTipo(t.getTipo());
            tDto.setNumero(formatarTelefone(t.getNumero(), t.getTipo()));
            return tDto;
        }).collect(Collectors.toList());

        response.setTelefones(telefonesDTO);

        ClienteResponseDTO.EnderecoResponseDTO endDTO = new ClienteResponseDTO.EnderecoResponseDTO();
        endDTO.setCep(formatarCep(cliente.getEndereco().getCep()));
        endDTO.setLogradouro(cliente.getEndereco().getLogradouro());
        endDTO.setBairro(cliente.getEndereco().getBairro());
        endDTO.setCidade(cliente.getEndereco().getCidade());
        endDTO.setUf(cliente.getEndereco().getUf());
        endDTO.setComplemento(cliente.getEndereco().getComplemento());

        response.setEndereco(endDTO);
        return response;
    }

    private String formatarCpf(String cpf) {
        return cpf.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }

    private String formatarCep(String cep) {
        return cep.replaceAll("(\\d{5})(\\d{3})", "$1-$2");
    }

    private String formatarTelefone(String numero, TipoTelefone tipo) {
        if (numero == null) return null;

        String num = numero.replaceAll("\\D", "");

        if (tipo == TipoTelefone.CELULAR && num.length() == 11) {
            return num.replaceAll("(\\d{2})(\\d{5})(\\d{4})", "($1) $2-$3");
        } else if (num.length() == 10) {
            return num.replaceAll("(\\d{2})(\\d{4})(\\d{4})", "($1) $2-$3");
        }

        return numero;
    }
}
