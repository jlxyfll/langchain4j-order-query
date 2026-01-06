package com.jiang;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang
 * @className: OrderQueryApplicationTests
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 21:00
 * @version: 1.0
 */

import com.jiang.service.OrderQueryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OrderQueryApplicationTests {

    @Autowired
    private OrderQueryService orderQueryService;

    @Test
    void testOrderQuery() {
        // 测试场景1: 查询具体订单
        String response1 = orderQueryService.processQuery("帮我查一下订单ORD-2024001的状态");
        System.out.println("测试1结果: " + response1);

        // 测试场景2: 查询客户订单
        String response2 = orderQueryService.processQuery("张三有哪些订单？");
        System.out.println("测试2结果: " + response2);

        // 测试场景3: 查询不存在的订单
        String response3 = orderQueryService.processQuery("订单ORD-9999的状态是什么？");
        System.out.println("测试3结果: " + response3);
    }
}