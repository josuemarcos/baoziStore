package com.baozi.baoziStore.service;

import com.baozi.baoziStore.dto.pedido.CriarPedidoDTO;
import com.baozi.baoziStore.exception.RecordNotFoundException;
import com.baozi.baoziStore.model.Cliente;
import com.baozi.baoziStore.model.Pedido;
import com.baozi.baoziStore.model.Produto;
import com.baozi.baoziStore.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public void criarPedido(CriarPedidoDTO criarPedidoDTO){
        Cliente cliente = clienteService.validaClienteSalvo(criarPedidoDTO.clienteId());
        Produto produto = produtoService.validarProdutoSalvo(criarPedidoDTO.produtoId());
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(criarPedidoDTO.quantidade());
        pedidoRepository.save(pedido);
    }

    public List<Pedido> listarPedidos(){
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPedidoPorId(Long id){
        return pedidoRepository.findById(id);
    }

    public Pedido validaPedidoSalvo(Long id){
        return buscarPedidoPorId(id)
                .orElseThrow(() -> new RecordNotFoundException("Pedido não encontrado!"));
    }

    public void removerPedido(Long id){
        Pedido pedido = validaPedidoSalvo(id);
        pedidoRepository.delete(pedido);
    }


}
