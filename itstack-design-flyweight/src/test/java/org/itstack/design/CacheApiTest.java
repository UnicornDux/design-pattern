package org.itstack.design;

import org.itstack.design.cache.CacheService;
import org.itstack.design.cache.impl.CacheServiceImpl;
import org.junit.Test;

public class CacheApiTest {

    @Test
    public void test_CacheService() {

        CacheService cacheService = new CacheServiceImpl();

        cacheService.set("user_name_01", "小傅哥", 1);
        String val01 = cacheService.get("user_name_01", 1);
        System.out.println("测试结果：" + val01);

    }

}
