package com.sliit.order.controller;

import com.sliit.order.model.OrderRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String orderTopic;

    public OrderController(KafkaTemplate<String, String> kafkaTemplate,
                           @Value("${topic.name}") String orderTopic) {
        this.kafkaTemplate = kafkaTemplate;
        this.orderTopic = orderTopic;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest order) {
        String eventPayload = String.format(
            "{\"orderId\":\"%s\",\"item\":\"%s\",\"quantity\":%d}",
            order.orderId(),
            order.item(),
            order.quantity()
        );

        kafkaTemplate.send(orderTopic, order.orderId(), eventPayload);
        log.info("Order created and published: {}", eventPayload);

        return ResponseEntity.ok("Order Created & Event Published");
    }
}
