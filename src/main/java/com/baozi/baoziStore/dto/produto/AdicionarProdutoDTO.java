package com.baozi.baoziStore.dto.produto;

import java.math.BigDecimal;

public record AdicionarProdutoDTO(
        boolean estoque,
        BigDecimal preco,
        String nome
) {
}
