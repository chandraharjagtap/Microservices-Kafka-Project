package com.kafka.purches.repository;

import com.kafka.purches.entity.PurchesOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchesRepository extends JpaRepository<PurchesOrder,String> {

}
