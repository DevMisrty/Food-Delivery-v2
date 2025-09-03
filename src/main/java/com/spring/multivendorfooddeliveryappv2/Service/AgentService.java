package com.spring.multivendorfooddeliveryappv2.Service;

import com.spring.multivendorfooddeliveryappv2.model.DeliveryAgent;

import java.util.List;

public interface AgentService {
    List<DeliveryAgent> getAllAvailableAgents();
}
