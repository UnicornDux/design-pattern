package org.itstack.design.handler;

import com.alibaba.fastjson.JSON;
import org.itstack.design.message.OrderMessage;

public class OrderMQHandler {

    public void onMessage(String message) {

        OrderMessage mq = JSON.parseObject(message, OrderMessage.class);

        mq.getUid();
        mq.getOrderId();
        mq.getCreateOrderTime();

        // ... 处理自己的业务
    }

}
