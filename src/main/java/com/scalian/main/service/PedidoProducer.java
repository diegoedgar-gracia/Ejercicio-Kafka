package com.scalian.main.service;

import com.scalian.main.domain.events.PedidoEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;


@Service
public class PedidoProducer {

    private final KafkaTemplate<String, PedidoEvent> template;
    private final String topic;

    public PedidoProducer(KafkaTemplate<String, PedidoEvent> template,
                          @Value("${app.kafka.topic}") String topic) {
        this.template = template;
        this.topic = topic;
    }

    public CompletableFuture<SendResult<String, PedidoEvent>> enviar(String key, PedidoEvent event) {
        return template.send(topic, key, event);
    }
}