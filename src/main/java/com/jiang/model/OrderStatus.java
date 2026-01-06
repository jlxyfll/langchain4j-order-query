package com.jiang.model;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang.model
 * @className: OrderStatus
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 20:57
 * @version: 1.0
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatus {
    private String orderId;
    private String status;
    private BigDecimal amount;
    private String customerName;
    private String orderDate;
}