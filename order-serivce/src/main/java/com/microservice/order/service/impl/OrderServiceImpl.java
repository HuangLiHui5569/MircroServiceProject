package com.microservice.order.service.impl;

import com.microservice.order.clients.UserClient;
import com.microservice.order.mapper.OrderMapper;
import com.microservice.order.pojo.Order;
import com.microservice.order.pojo.User;
import com.microservice.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper om;

    @Autowired
    private UserClient userClient;

    @Override
    public Order getById(Long id) {
        Order order=om.getById(id);
        User user=userClient.getUserById(order.getUserId());

        order.setUser(user);
        return order;
    }
}
