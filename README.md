# 🧑‍💻 Práctica: Integrar Apache Kafka

-----

Extender el proyecto Spring Boot que ya tienes para que **publique y consuma eventos en Apache Kafka**, aplicando los conceptos vistos en la presentación:

  * Topics
  * Producers / Consumers
  * Particiones y grupos de consumidores
  * Manejo de offset con commit manual
  * JSON vs Avro (opcional avanzado)

-----

## 🚀 Punto de partida

-----

Usar el **proyecto Spring** que ya tenéis (por ejemplo un API REST de `Usuario, pedidos`).

Supongamos que tenéis una entidad principal, por ejemplo:

```
// Ejemplo, pueden adaptarlo a su dominio
class Order {
    Long id;
    String customerEmail;
    String status; // CREATED, PAID, SHIPPED...
}
```

Si vuestro proyecto es de usuarios, productos, etc., solo cambiad los nombres, pero mantened la misma idea de eventos.

-----

## 🛠️ Crear el topic y levantar Kafka

-----

1.  Levantar Kafka en local con Docker (pueden usar docker-compose que vimos en el curso).
2.  Crear un topic llamado:
    ```
    orders-events
    ```
    (o el nombre que encaje con vuestro dominio, pero similar).
3.  Configurar en `application.yml` o `application.properties`:
      * `bootstrap.servers`
      * `group.id` para el consumer

-----

## 📤 Producer: publicar eventos desde el servicio Spring

-----

### Requisito

Cada vez que en el proyecto se cree o actualice la entidad principal (p.ej. `Order`):

  * El servicio debe publicar un **evento JSON** en el topic `orders-events`.

Ejemplo de payload mínimo:

```
{
  "orderId": 123,
  "status": "CREATED",
  "timestamp": "2025-11-12T10:15:30Z"
}
```

### Tareas

1.  Añadir dependencia de Spring Kafka (`spring-kafka`) en el `pom.xml` o `build.gradle`.
2.  Crear una clase `OrderEvent` (o equivalente de vuestro dominio).
3.  Crear un **producer service**, por ejemplo:
    ```
    @Service
    public class OrderEventProducer {
        private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

        public OrderEventProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
            this.kafkaTemplate = kafkaTemplate;
        }

        public void sendOrderCreated(Order order) {
            OrderEvent event = new OrderEvent(order.getId(), "CREATED", Instant.now());
            kafkaTemplate.send("orders-events", order.getId().toString(), event);
        }
    }
    ```
4.  Desde el servicio de negocio (por ejemplo `OrderService`), llamar al producer cuando:
      * se cree un pedido (`CREATE`)
      * se actualice el estado (`status`)

**Entrega**:

  * Código del producer
  * Captura de logs mostrando que los eventos se envían cuando llaman al endpoint REST

-----

## 👂 Consumer: microservicio “falso” dentro del mismo proyecto

-----

### Requisito

Crear un **consumer** dentro del mismo proyecto que simule otro microservicio, por ejemplo un servicio de **Notificaciones** o **Analytics**, que:

  * Escuche el topic `orders-events`
  * Escriba en los logs algo como:
    `"AnalyticsService - recibido evento de pedido 123 con estado CREATED"`

### Tareas

1.  Crear una clase consumer, por ejemplo:
    ```
    @Component
    public class OrderEventsConsumer {

        @KafkaListener(topics = "orders-events", groupId = "analytics-service")
        public void listen(OrderEvent event) {
            // Por ahora solo log
            log.info("AnalyticsService - recibido evento: {}", event);
        }
    }
    ```
2.  Verificar que al crear/actualizar un pedido vía REST:
      * Se imprime el log del producer (evento enviado)
      * Se imprime el log del consumer (evento recibido)

**Entrega**:

  * Código del consumer
  * Captura de logs del consumer recibiendo eventos

-----

## 🔄 Manejo de offset con commit manual y simulación de fallo

-----

Ahora entra la parte interesante del curso: **offset y fallos**.

### Requisito

Modificar el consumer para que:

  * Use **commit manual del offset**
  * Solo haga commit después de procesar correctamente el evento
  * Simule un fallo para demostrar que el evento se re-procesa

### Tareas

1.  Configurar el listener para usar `Acknowledgment`:
    ```
    @KafkaListener(topics = "orders-events", groupId = "analytics-service")
    public void listen(OrderEvent event, Acknowledgment ack) {
        try {
            // Simular procesamiento
            procesarEvento(event);
            // Hacer commit manual
            ack.acknowledge();
        } catch (Exception e) {
            log.error("Error procesando evento: {}", event, e);
            // No hacer ack -> el mensaje se reintentará
            throw e;
        }
    }
    ```
2.  Implementar `procesarEvento` de forma que:
      * Para un cierto `orderId` simulado (por ejemplo `orderId == 5`), lance una excepción a propósito.
3.  Probar el escenario:
      * Crear varios pedidos (`orderId` 1, 2, 3, 4, 5, 6…).
      * Ver en logs cómo:
          * El evento con `orderId` 5 provoca error.
          * Al reiniciar la aplicación, ese evento se **vuelve a procesar** (y si sigues provocando el error, se seguirá reintentando).

**Entrega**:

  * Código del consumer con `Acknowledgment`
  * Capturas de logs donde se vea:
      * Procesamiento correcto de algunos eventos
      * Error en un evento concreto
      * Re-procesamiento tras reinicio

-----

## ✨ (Opcional Avanzado) JSON vs Avro

-----

Para quien quiera ir un paso más:

1.  Mantener el topic `orders-events-json` con JSON.
2.  Crear un segundo topic `orders-events-avro`.
3.  Configurar Avro + Schema Registry (puede ser con Confluent en Docker).
4.  Duplicar el producer para enviar la misma información en Avro.
5.  Comparar:
      * Tamaño de los mensajes (JSON vs Avro)
      * Facilidad de debugging
      * Validación de esquema

**Entrega (opcional)**:

  * Capturas o notas sobre la comparación JSON vs Avro

-----

## ✅ Criterios de aceptación

-----

1.  Enviar **eventos Kafka** desde el proyecto Spring cuando se llama a un endpoint REST.
2.  Tener un **consumer funcional** en el mismo proyecto que lea esos eventos.
3.  Demostrar con logs un escenario de:
      * Evento procesado correctamente con commit manual
      * Evento que falla y se re-procesa al reiniciar el consumidor
4.  (Opcional) Mostrar entendimiento de JSON vs Avro.

-----
