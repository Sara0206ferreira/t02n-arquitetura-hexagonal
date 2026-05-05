package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto;

import java.util.List;

public record PedidoEventDTO(
        String zipCode,
        Long customerId,
        List<ItemEventDTO> orderItems,
        String origin,
        String occurredAt
) {
    public record ItemEventDTO(Long sku, Integer amount) {}
}