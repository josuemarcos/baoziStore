package com.baozi.baoziStore.service;

import com.baozi.baoziStore.dto.cliente.AdicionarClienteDTO;
import com.baozi.baoziStore.exception.RecordNotFoundException;
import com.baozi.baoziStore.mapper.cliente.AdicionarClienteMapper;
import com.baozi.baoziStore.model.Cliente;
import com.baozi.baoziStore.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public void adicionarCliente(AdicionarClienteDTO adicionarClienteDTO){
        Cliente cliente = AdicionarClienteMapper.AdicionarClienteDTOToCliente(adicionarClienteDTO);
        clienteRepository.save(cliente);
    }

    public List<Cliente> listarClientes(){
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarClientePorId(Long id){
        return clienteRepository.findById(id);
    }

    public void removerCliente(Long id){
        Cliente cliente = validaClienteSalvo(id);
        clienteRepository.delete(cliente);
    }

    public Cliente validaClienteSalvo(Long id){
        return buscarClientePorId(id)
                .orElseThrow( () -> new RecordNotFoundException("Cliente não encontrado!"));
    }
}
