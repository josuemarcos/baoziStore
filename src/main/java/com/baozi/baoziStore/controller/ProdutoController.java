package com.baozi.baoziStore.controller;

import com.baozi.baoziStore.dto.produto.AdicionarProdutoDTO;
import com.baozi.baoziStore.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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


}
