package com.baozi.baoziStore.dto.pedido;

import com.baozi.baoziStore.dto.cliente.BuscarClienteDTO;
import com.baozi.baoziStore.dto.produto.BuscarProdutoDTO;

public record BuscarPedidoDTO(
        Long id,
        BuscarClienteDTO cliente,
        BuscarProdutoDTO produto,
        Integer quantidade
) {
}
