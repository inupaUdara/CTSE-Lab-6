package com.sliit.order.model;

public record OrderRequest(String orderId, String item, int quantity) {
}
