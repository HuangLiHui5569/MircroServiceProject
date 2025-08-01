package com.microservice.order.controller;

import com.microservice.order.pojo.Order;
import com.microservice.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService os;
    @GetMapping("/{orderId}")
    public Order getById(@PathVariable Long orderId){
        Order getbyid=os.getById(orderId);
        return getbyid;
    }
}
