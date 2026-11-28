package com.baozi.baoziStore.repository;

import com.baozi.baoziStore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {
}
