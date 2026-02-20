package com.kafka.purches.consumer;

import com.kafka.purches.entity.Order;
import com.kafka.purches.entity.PurchesOrder;
import com.kafka.purches.repository.PurchesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ConsumerServices {

    @Autowired
    private PurchesRepository purchesRepository;

    @KafkaListener(topics = "order-topic", groupId = "notification-group")
    public void consume(Order order) {
        // logger.info("consume services {}" ,order);
        System.out.println("EVENT RECEIVED: " + order);

        PurchesOrder purchesOrder=new PurchesOrder();
        purchesOrder.setPurchesId(order.getOrderId());
        purchesOrder.setOrderId(order.getOrderId());
        purchesOrder.setPrice(order.getQuantity());
        purchesOrder.setQuantity(order.getQuantity());

        purchesRepository.save(purchesOrder);


    }
}
