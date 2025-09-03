package com.spring.multivendorfooddeliveryappv2.respository;

import com.spring.multivendorfooddeliveryappv2.model.DeliveryAgent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryAgentRepository extends ListCrudRepository<DeliveryAgent,Long> {
}
