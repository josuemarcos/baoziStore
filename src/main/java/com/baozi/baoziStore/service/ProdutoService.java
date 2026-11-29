package com.baozi.baoziStore.service;

import com.baozi.baoziStore.dto.produto.AdicionarProdutoDTO;
import com.baozi.baoziStore.exception.RecordNotFoundException;
import com.baozi.baoziStore.mapper.cliente.AdicionarClienteMapper;
import com.baozi.baoziStore.mapper.produto.AdicionarProdutoMapper;
import com.baozi.baoziStore.model.Produto;
import com.baozi.baoziStore.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public void adicionarProduto(AdicionarProdutoDTO adicionarProdutoDTO) {
        Produto produto = AdicionarProdutoMapper.adicionarProdutoDTOtoProduto(adicionarProdutoDTO);
        produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarProdutoPorId(Long id) {
        return produtoRepository.findById(id);
    }

    public void removerProduto(Long id) {
        Produto produto = validarProdutoSalvo(id);
        produtoRepository.delete(produto);
    }

    public Produto validarProdutoSalvo(Long id) {
        return buscarProdutoPorId(id)
                .orElseThrow(() -> new RecordNotFoundException("Produto não encontrado!"));
    }
}
