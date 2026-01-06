package com.jiang.service;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang.service
 * @className: OrderService
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 20:58
 * @version: 1.0
 */

import com.jiang.model.OrderStatus;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class OrderService {

    private static final Map<String, OrderStatus> mockOrderDB = new HashMap<>();

    static {
        mockOrderDB.put("ORD-2024001", new OrderStatus("ORD-2024001", "已发货", new BigDecimal(123.03), "张三", "2024-01-15"));
        mockOrderDB.put("ORD-2024002", new OrderStatus("ORD-2024002", "待付款", new BigDecimal(890.50), "李四", "2024-01-16"));
        mockOrderDB.put("ORD-2024003", new OrderStatus("ORD-2024003", "已完成", new BigDecimal(2150.00), "王五", "2024-01-14"));
    }

    /**
     * 订单查询工具方法
     * 使用@Tool注解声明为可被LLM调用的工具
     */
    @Tool("查询订单状态信息，包括订单金额、客户名称、订单日期等")
    public OrderStatus getOrderStatus(String orderId) {
        log.info("【工具调用】查询订单: {}", orderId);

        OrderStatus order = mockOrderDB.get(orderId);
        if (order == null) {
            log.warn("订单未找到: {}", orderId);
            return new OrderStatus(orderId, "未找到", new BigDecimal(0.0), "未知", "未知");
        }

        log.info("查询结果: {}", order);
        return order;
    }

    /**
     * 批量查询工具（可选）
     */
    @Tool("根据客户名称查询所有订单")
    public Map<String, OrderStatus> getOrdersByCustomer(String customerName) {
        log.info("【工具调用】查询客户订单: {}", customerName);
        Map<String, OrderStatus> result = new HashMap<>();
        mockOrderDB.forEach((id, order) -> {
            if (order.getCustomerName().equals(customerName)) {
                result.put(id, order);
            }
        });
        return result;
    }
}
