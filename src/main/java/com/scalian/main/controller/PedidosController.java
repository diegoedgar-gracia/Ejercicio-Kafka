package com.scalian.main.controller;

import java.math.BigDecimal;

import com.scalian.main.domain.events.PedidoEvent;
import com.scalian.main.service.PedidoProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidosController {

    private final PedidoProducer producer;

    public PedidosController(PedidoProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/{cliente}/{id}")
    public ResponseEntity<?> crear(@PathVariable String cliente,
                                   @PathVariable Long id,
                                   @RequestParam(defaultValue = "CREADO") String estado,
                                   @RequestParam(defaultValue = "100.00") BigDecimal importe) {
        var event = new PedidoEvent(id, cliente, importe, estado);
        return ResponseEntity.accepted().body(
                producer.enviar(cliente, event)
        );
    }
}
