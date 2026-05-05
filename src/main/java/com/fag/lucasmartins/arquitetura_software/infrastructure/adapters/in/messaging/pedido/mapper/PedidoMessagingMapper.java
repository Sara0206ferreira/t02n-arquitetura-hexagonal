package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventDTO;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class PedidoMessagingMapper {

    public static PedidoBO toDomain(PedidoEventDTO dto) {
        PedidoBO pedidoBO = new PedidoBO();

        // 1. ID do pedido (UUID)
        pedidoBO.setId(UUID.randomUUID());

        // 2. Pessoa/Cliente
        PessoaBO pessoa = new PessoaBO();
        pessoa.setId(dto.customerId().intValue());
        pedidoBO.setPessoa(pessoa);

        // 3. CEP
        pedidoBO.setCep(dto.zipCode());

        // 4. Conversão dos Itens
        if (dto.orderItems() != null) {
            List<PedidoProdutoBO> itensBo = dto.orderItems().stream()
                    .map(itemDto -> {
                        PedidoProdutoBO itemPedido = new PedidoProdutoBO();


                        ProdutoBO produto = new ProdutoBO();
                        produto.setId(itemDto.sku().intValue());

                        itemPedido.setProduto(produto);
                        itemPedido.setQuantidade(itemDto.amount());

                        return itemPedido;
                    })
                    .collect(Collectors.toList());

            pedidoBO.setItens(itensBo);
        }

        return pedidoBO;
    }
}