package com.scalian.main.service;

import com.scalian.main.domain.events.PedidoEvent;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PedidoAvroProducer {

    private final KafkaTemplate<String, PedidoEvent> template;
    private final String topic;

    public PedidoAvroProducer(KafkaTemplate<String, PedidoEvent> template,
                              @Value("${app.kafka.topic}") String topic) {
        this.template = template;
        this.topic = topic;
    }

    public RecordMetadata enviarSync(String key, PedidoEvent event) throws Exception {
        return template.send(topic, key, event).get().getRecordMetadata();
    }
}