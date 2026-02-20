package com.kafka.purches.service;

import com.kafka.purches.entity.Order;
import com.kafka.purches.entity.PurchesOrder;
import com.kafka.purches.repository.PurchesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class PurchesService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PurchesRepository purchesRepository;

    public PurchesOrder create(PurchesOrder purchesOrder){
        String string = UUID.randomUUID().toString();
        purchesOrder.setPurchesId(string);
        PurchesOrder purches = purchesRepository.save(purchesOrder);
        return purches;
    }

    public List<PurchesOrder> getAllPurchesOrder(){
        return purchesRepository.findAll();
    }

 //   @KafkaListener(topics = "order-topic", groupId = "purches-group")
    public PurchesOrder getPurchesOrder(String id){

        PurchesOrder purchesOrder = purchesRepository.findById(id).orElseThrow();


        String url = "http://localhost:8081/orders/"+purchesOrder.getOrderId();
        Order forObject = restTemplate.getForObject(url, Order.class);


      purchesOrder.setOrders(Arrays.asList(forObject));

      return purchesOrder;

    }



}
