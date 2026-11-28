package com.baozi.baoziStore.dto.produto;

import java.math.BigDecimal;

public record BuscarProdutoDTO(
        Long id,
        boolean estoque,
        BigDecimal preco,
        String nome
) {
}
