package org.itstack.design.cuisine.impl;

import org.itstack.design.OrderAdapterService;
import org.itstack.design.service.OrderService;

public class InsideOrderService implements OrderAdapterService {

    private OrderService orderService = new OrderService();

    public boolean isFirst(String uId) {
        return orderService.queryUserOrderCount(uId) <= 1;
    }

}
