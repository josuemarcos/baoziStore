package com.baozi.baoziStore.controller;

import com.baozi.baoziStore.dto.cliente.AdicionarClienteDTO;
import com.baozi.baoziStore.dto.cliente.BuscarClienteDTO;
import com.baozi.baoziStore.mapper.cliente.BuscarClienteMapper;
import com.baozi.baoziStore.model.Cliente;
import com.baozi.baoziStore.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Void> adicionarCliente(@RequestBody @Valid AdicionarClienteDTO adicionarClienteDTO){
        clienteService.adicionarCliente(adicionarClienteDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<BuscarClienteDTO>>  listarClientes(){
        List<Cliente> clientes = clienteService.listarClientes();
        List<BuscarClienteDTO> clientesDto = clientes
                .stream()
                .map(BuscarClienteMapper::clienteToBuscarClienteDTO)
                .toList();
        return ResponseEntity.ok(clientesDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BuscarClienteDTO>  buscarCliente(@PathVariable long id){
        Cliente cliente = clienteService.validaClienteSalvo(id);
        return ResponseEntity.ok(BuscarClienteMapper.clienteToBuscarClienteDTO(cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerCliente(@PathVariable long id){
        Cliente cliente = clienteService.validaClienteSalvo(id);
        clienteService.removerCliente(cliente);
        return ResponseEntity.noContent().build();
    }

}
