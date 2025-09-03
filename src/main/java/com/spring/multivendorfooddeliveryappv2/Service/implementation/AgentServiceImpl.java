package com.spring.multivendorfooddeliveryappv2.Service.implementation;

import com.spring.multivendorfooddeliveryappv2.Service.AgentService;
import com.spring.multivendorfooddeliveryappv2.model.DeliveryAgent;
import com.spring.multivendorfooddeliveryappv2.respository.DeliveryAgentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AgentServiceImpl implements AgentService {
    private final DeliveryAgentRepository deliveryAgentRepository;

    @Override
    public List<DeliveryAgent> getAllAvailableAgents() {
        return deliveryAgentRepository.findAll()
                .stream()
                .filter(agent -> agent.getAvailability().before(new Date(System.currentTimeMillis())))
                .collect(Collectors.toList());
    }
}
