package com.kafka.purches.controller;

import com.kafka.purches.entity.PurchesOrder;
import com.kafka.purches.service.PurchesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purches")
public class PurchesController {

    @Autowired
    private PurchesService purchesService;

    @PostMapping
    public ResponseEntity<PurchesOrder> create(@RequestBody PurchesOrder purchesOrder){
        PurchesOrder purchesOrder1 = purchesService.create(purchesOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(purchesOrder1);
    }

    @GetMapping
    public ResponseEntity<List<PurchesOrder>> getAll(){
        List<PurchesOrder> allPurchesOrder = purchesService.getAllPurchesOrder();
        return ResponseEntity.ok(allPurchesOrder);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchesOrder> getSinglePurches(@PathVariable String id){
        PurchesOrder purchesOrder = purchesService.getPurchesOrder(id);
        return ResponseEntity.ok(purchesOrder);
    }
}
