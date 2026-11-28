package com.baozi.baoziStore.dto.pedido;

public record CriarPedidoDTO(
        Long clienteId,
        Long produtoId,
        Integer quantidade
) {
}
