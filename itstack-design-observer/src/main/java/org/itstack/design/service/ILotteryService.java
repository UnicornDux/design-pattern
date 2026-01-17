package org.itstack.design.service;

import org.itstack.design.common.LotteryResult;

public interface ILotteryService {

    LotteryResult doDraw(String uId);

}
