package com.baozi.baoziStore.controller;

import com.baozi.baoziStore.dto.pedido.CriarPedidoDTO;
import com.baozi.baoziStore.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
