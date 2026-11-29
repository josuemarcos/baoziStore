package com.baozi.baoziStore.mapper.pedido;

import com.baozi.baoziStore.dto.pedido.BuscarPedidoDTO;
import com.baozi.baoziStore.dto.produto.BuscarProdutoDTO;
import com.baozi.baoziStore.mapper.cliente.BuscarClienteMapper;
import com.baozi.baoziStore.mapper.produto.BuscarProdutoMapper;
import com.baozi.baoziStore.model.Pedido;

public class BuscarPedidoMapper {
    public static BuscarPedidoDTO PedidoToBuscarPedidoDTO(Pedido pedido) {
        return new BuscarPedidoDTO(
                pedido.getId(),
                BuscarClienteMapper.clienteToBuscarClienteDTO(pedido.getCliente()),
                BuscarProdutoMapper.produtoToBuscarProdutoDTO(pedido.getProduto()),
                pedido.getQuantidade()
        );
    }
}
