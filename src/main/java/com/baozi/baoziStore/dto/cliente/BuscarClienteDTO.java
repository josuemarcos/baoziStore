package com.baozi.baoziStore.dto.cliente;

import java.time.LocalDate;

public record BuscarClienteDTO(
        Long id,
        String name,
        LocalDate clienteDesde
) {
}
