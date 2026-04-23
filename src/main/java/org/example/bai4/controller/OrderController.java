package org.example.bai4.controller;



import org.example.bai4.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam Long productId,
                           @RequestParam int quantity) {

        return orderService.checkout(productId, quantity);
    }
}
