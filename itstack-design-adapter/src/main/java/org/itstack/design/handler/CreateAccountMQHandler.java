package org.itstack.design.handler;

import com.alibaba.fastjson.JSON;
import org.itstack.design.message.CreateAccount;

public class CreateAccountMQHandler {

    public void onMessage(String message) {

        CreateAccount mq = JSON.parseObject(message, CreateAccount.class);

        mq.getNumber();
        mq.getAccountDate();

        // ... 处理自己的业务
    }

}
