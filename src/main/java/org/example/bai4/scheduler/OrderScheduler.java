package org.example.bai4.scheduler;


import org.example.bai4.service.OrderService;
import org.springframework.scheduling.annotation.*;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class OrderScheduler {

    private final OrderService orderService;

    public OrderScheduler(OrderService orderService) {
        this.orderService = orderService;
    }

    @Scheduled(fixedRate = 60000)
    public void autoCancel() {
        orderService.releaseExpiredOrders();
    }
}
