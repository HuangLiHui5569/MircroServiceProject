package com.microservice.order.service;


import com.microservice.order.pojo.Order;
import org.apache.ibatis.annotations.Param;

public interface OrderService {

    Order getById(Long id);
}
