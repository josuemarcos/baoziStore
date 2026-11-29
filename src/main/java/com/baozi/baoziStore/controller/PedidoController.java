package com.baozi.baoziStore.controller;

import com.baozi.baoziStore.dto.pedido.BuscarPedidoDTO;
import com.baozi.baoziStore.dto.pedido.CriarPedidoDTO;
import com.baozi.baoziStore.mapper.pedido.BuscarPedidoMapper;
import com.baozi.baoziStore.model.Pedido;
import com.baozi.baoziStore.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Void> criarPedido(@RequestBody CriarPedidoDTO criarPedidoDTO){
        pedidoService.criarPedido(criarPedidoDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<BuscarPedidoDTO>> listarPedidos(){
        List<Pedido> pedidos = pedidoService.listarPedidos();
        List<BuscarPedidoDTO> pedidosDTO = pedidos
                .stream()
                .map(BuscarPedidoMapper::PedidoToBuscarPedidoDTO)
                .toList();
        return ResponseEntity.ok(pedidosDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPedidoPorId(@PathVariable Long id){
        Pedido pedido = pedidoService.validaPedidoSalvo(id);
        return ResponseEntity.ok(pedido);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPedidoPorId(@PathVariable Long id){
        pedidoService.removerPedido(id);
        return ResponseEntity.noContent().build();
    }
}
