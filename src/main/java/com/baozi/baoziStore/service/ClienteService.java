package com.baozi.baoziStore.service;

import com.baozi.baoziStore.dto.cliente.AdicionarClienteDTO;
import com.baozi.baoziStore.mapper.cliente.AdicionarClienteMapper;
import com.baozi.baoziStore.model.Cliente;
import com.baozi.baoziStore.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public void adicionarCliente(AdicionarClienteDTO adicionarClienteDTO){
        Cliente cliente = AdicionarClienteMapper.AdicionarClienteDTOToCliente(adicionarClienteDTO);
        clienteRepository.save(cliente);
    }
}
