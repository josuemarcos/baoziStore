package com.baozi.baoziStore.mapper.produto;

import com.baozi.baoziStore.dto.produto.AdicionarProdutoDTO;
import com.baozi.baoziStore.model.Produto;

public class AdicionarProdutoMapper {

    public static Produto adicionarProdutoDTOtoProduto(AdicionarProdutoDTO dto){
        Produto produto = new Produto();
        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());
        produto.setEstoque(dto.estoque());
        return produto;
    }
}
