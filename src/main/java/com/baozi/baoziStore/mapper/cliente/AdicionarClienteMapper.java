package com.baozi.baoziStore.mapper.cliente;

import com.baozi.baoziStore.dto.cliente.AdicionarClienteDTO;
import com.baozi.baoziStore.model.Cliente;

public class AdicionarClienteMapper {
    public static Cliente AdicionarClienteDTOToCliente(AdicionarClienteDTO adicionarClienteDTO){
        Cliente cliente = new Cliente();
        cliente.setNome(adicionarClienteDTO.name());
        cliente.setClienteDesde(adicionarClienteDTO.clienteDesde());
        return cliente;
    }
}
