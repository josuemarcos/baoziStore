package com.baozi.baoziStore.mapper.cliente;

import com.baozi.baoziStore.dto.cliente.BuscarClienteDTO;
import com.baozi.baoziStore.model.Cliente;

public class BuscarClienteMapper {
    public static BuscarClienteDTO clienteToBuscarClienteDTO(Cliente cliente){
        return new BuscarClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getClienteDesde()
        );
    }
}
