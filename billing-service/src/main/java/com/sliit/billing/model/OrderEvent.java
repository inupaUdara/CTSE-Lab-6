package com.sliit.billing.model;

public record OrderEvent(String orderId, String item, int quantity) {
}
