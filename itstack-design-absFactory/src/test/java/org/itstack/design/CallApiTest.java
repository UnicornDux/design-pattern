package org.itstack.design;

import com.alibaba.fastjson.JSON;
import org.itstack.design.Activity;
import org.itstack.design.controller.ActivityController;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 */
public class CallApiTest {

    private Logger logger = LoggerFactory.getLogger(CallApiTest.class);

    private ActivityController activityController = new ActivityController();

    @Test
    public void test_queryActivityInfo() {
        Long req = 10001L;
        Activity activity = activityController.queryActivityInfo(req);
        logger.info("测试结果：{} {}", req, JSON.toJSONString(activity));
    }

}
