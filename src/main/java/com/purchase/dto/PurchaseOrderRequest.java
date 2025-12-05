package com.purchase.dto;

import java.util.List;
import lombok.Data;

@Data
public class PurchaseOrderRequest {
    private Long buyerId;
    private Long supplierId;

    private List<OrderItem> items;

    @Data
    public static class OrderItem {
        private Long productId;
        private int quantity;
    }
}
