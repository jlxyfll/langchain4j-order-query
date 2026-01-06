package com.jiang.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang.service
 * @className: OrderQueryAssistant
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 20:58
 * @version: 1.0
 */

public interface OrderQueryAssistant {

    @SystemMessage({
            "你是一个智能订单查询助手。",
            "当用户询问订单信息时，你需要：",
            "1. 如果用户提供了订单ID，调用getOrderStatus工具查询",
            "2. 如果用户提供了客户名称，调用getOrdersByCustomer工具查询",
            "3. 将查询结果用自然语言清晰回复给用户",
            "4. 如果查询不到，明确告知用户",
            "5. 不要编造任何订单信息"
    })
    String chat(@UserMessage String userMessage);

    @SystemMessage("你是一个专业的订单查询助手，请帮助用户查询订单状态")
    String queryOrder(@UserMessage @V("query") String query, @V("orderId") String orderId);
}
