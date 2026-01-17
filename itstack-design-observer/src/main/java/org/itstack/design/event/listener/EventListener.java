package org.itstack.design.event.listener;

import org.itstack.design.common.LotteryResult;

public interface EventListener {

    void doEvent(LotteryResult result);

}
