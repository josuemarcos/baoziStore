package com.baozi.baoziStore.mapper.produto;

import com.baozi.baoziStore.dto.produto.BuscarProdutoDTO;
import com.baozi.baoziStore.model.Produto;

public class BuscarProdutoMapper {
    public static BuscarProdutoDTO produtoToBuscarProdutoDTO(Produto produto){
        return new BuscarProdutoDTO(
                produto.getId(),
                produto.isEstoque(),
                produto.getPreco(),
                produto.getNome()
        );
    }
}
