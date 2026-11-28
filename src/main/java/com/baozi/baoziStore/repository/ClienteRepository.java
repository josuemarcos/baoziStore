package com.baozi.baoziStore.repository;

import com.baozi.baoziStore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
