package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.listener;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper.PedidoMessagingMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoQueueListener {

    private final PedidoServicePort pedidoService;

    public PedidoQueueListener(PedidoServicePort pedidoService) {
        this.pedidoService = pedidoService;
    }

    @SqsListener("${aws.sqs.queue.pedido}")
    public void listen(PedidoEventDTO message) {
        try {

            var pedidoBO = PedidoMessagingMapper.toDomain(message);


            pedidoService.criarPedido(pedidoBO);


            System.out.println(">>> SUCESSO: Mensagem SQS processada. Cliente: " + message.customerId());
        } catch (Exception e) {
            System.err.println("Erro ao processar SQS: " + e.getMessage());
            throw e;
        }
    }
}