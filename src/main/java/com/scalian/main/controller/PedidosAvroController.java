package com.scalian.main.controller;


import java.math.BigDecimal;
import java.util.Map;

import com.scalian.main.domain.events.PedidoEvent;
import com.scalian.main.domain.events.PedidoEvent;
import com.scalian.main.service.PedidoAvroProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos-avro")
public class PedidosAvroController {

    private final PedidoAvroProducer producer;

    public PedidosAvroController(PedidoAvroProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/{cliente}/{id}")
    public ResponseEntity<?> crear(@PathVariable String cliente,
                                   @PathVariable Long id,
                                   @RequestParam(defaultValue = "CREADO") String estado,
                                   @RequestParam(defaultValue = "100.00") BigDecimal importe) {
        // Construir el record Avro
        var event = PedidoEvent.newBuilder()
                .setPedidoId(id)
                .setCliente(cliente)
                .setImporte(importe.doubleValue())
                .setEstado(estado)
                .build();

        try {
            var md = producer.enviarSync(cliente, event);
            return ResponseEntity.ok(Map.of(
                    "topic", md.topic(),
                    "partition", md.partition(),
                    "offset", md.offset(),
                    "timestamp", md.timestamp()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error al enviar a Kafka Avro: " + e.getMessage());
        }
    }
}
