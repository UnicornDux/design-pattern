package org.itstack.design.handler;

import com.alibaba.fastjson.JSON;
import org.itstack.design.message.POPOrderMessage;

public class POPOrderDeliveredHandler {

    public void onMessage(String message) {

        POPOrderMessage mq = JSON.parseObject(message, POPOrderMessage.class);

        mq.getuId();
        mq.getOrderId();
        mq.getOrderTime();

        // ... 处理自己的业务
    }

}
