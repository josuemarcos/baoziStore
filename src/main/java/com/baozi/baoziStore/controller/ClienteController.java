package com.baozi.baoziStore.controller;

import com.baozi.baoziStore.dto.cliente.AdicionarClienteDTO;
import com.baozi.baoziStore.dto.cliente.BuscarClienteDTO;
import com.baozi.baoziStore.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Void> adicionarCliente(@RequestBody AdicionarClienteDTO adicionarClienteDTO){
        clienteService.adicionarCliente(adicionarClienteDTO);
        return ResponseEntity.ok().build();
    }
}
