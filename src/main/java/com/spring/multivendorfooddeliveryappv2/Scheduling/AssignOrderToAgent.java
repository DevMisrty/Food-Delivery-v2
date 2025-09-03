package com.spring.multivendorfooddeliveryappv2.Scheduling;

import com.spring.multivendorfooddeliveryappv2.Service.AgentService;
import com.spring.multivendorfooddeliveryappv2.Service.OrdersService;
import com.spring.multivendorfooddeliveryappv2.model.DeliveryAgent;
import com.spring.multivendorfooddeliveryappv2.model.OrderStatus;
import com.spring.multivendorfooddeliveryappv2.model.Orders;
import com.spring.multivendorfooddeliveryappv2.respository.DeliveryAgentRepository;
import com.spring.multivendorfooddeliveryappv2.respository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class AssignOrderToAgent {

    private final OrdersService ordersService;
    private final AgentService agentService;
    private final OrdersRepository ordersRepository;
    private final DeliveryAgentRepository deliveryAgentRepository;

    @Scheduled(cron = "0 * * * * *")
    public void assignOrderToAgent(){

        log.info("Assign order to agent method started");

        List<DeliveryAgent> agents = agentService.getAllAvailableAgents();
        if(agents.isEmpty())return;
        List<Orders> orders = ordersService.getAllOutForDeliveryOrdersLimit(agents.size());
        if(orders.isEmpty())return;

        int i=0;
        for(Orders order : orders){
            order.setAgent(agents.get(i));
            agents.get(i).setAvailability(new Date(System.currentTimeMillis() + 1000 * 60 *2));
            ordersService.saveOrder(order);
            deliveryAgentRepository.save(agents.get(i));

            log.info("{}, agent has assigned your package, order {}", agents.get(i).getFirstName(), order.getOrderId());
            i++;
        }
    }

    @Scheduled(cron = "0 * * * * *")
    public void changeStatus(){
        List<Orders> orders = ordersService.getAllOutForDeliveryOrders()
                .stream()
                .filter(orders1 -> orders1.getAgent()!=null)
                .filter(orders1 -> orders1.getAgent().getAvailability().before(new Date(System.currentTimeMillis())))
                .collect(Collectors.toList());;
        for(Orders order : orders){

            log.info("agent, {} has delivered your pacakage, order id {}", order.getAgent().getFirstName(), order.getOrderId());

            order.setStatus(OrderStatus.DELIVERED);
            order.setAgent(null);
            ordersRepository.save(order);
        }
    }
}
