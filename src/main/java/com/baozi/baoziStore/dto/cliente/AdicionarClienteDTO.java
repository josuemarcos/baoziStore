package com.baozi.baoziStore.dto.cliente;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record AdicionarClienteDTO(
        @NotBlank(message = "O nome do cliente é obrigatório!")
        String name,
        LocalDate clienteDesde
) {
}
