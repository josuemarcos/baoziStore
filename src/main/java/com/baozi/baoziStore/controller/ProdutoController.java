package com.baozi.baoziStore.controller;

import com.baozi.baoziStore.dto.produto.AdicionarProdutoDTO;
import com.baozi.baoziStore.dto.produto.BuscarProdutoDTO;
import com.baozi.baoziStore.mapper.cliente.BuscarClienteMapper;
import com.baozi.baoziStore.mapper.produto.BuscarProdutoMapper;
import com.baozi.baoziStore.model.Produto;
import com.baozi.baoziStore.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Void> adicionarProduto(@RequestBody AdicionarProdutoDTO adicionarProdutoDTO) {
        produtoService.adicionarProduto(adicionarProdutoDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<BuscarProdutoDTO>> buscarProdutos() {
        List<Produto> produtos = produtoService.listarProdutos();
        List<BuscarProdutoDTO> produtosDTO = produtos
                .stream()
                .map(BuscarProdutoMapper::produtoToBuscarProdutoDTO)
                .toList();
        return ResponseEntity.ok(produtosDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BuscarProdutoDTO> buscarProduto(@PathVariable Long id) {
        Produto produto = produtoService.validarProdutoSalvo(id);
        return ResponseEntity.ok(BuscarProdutoMapper.produtoToBuscarProdutoDTO(produto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerProduto(@PathVariable Long id) {
        Produto produto = produtoService.validarProdutoSalvo(id);
        produtoService.removerProduto(produto);
        return ResponseEntity.noContent().build();
    }


}
