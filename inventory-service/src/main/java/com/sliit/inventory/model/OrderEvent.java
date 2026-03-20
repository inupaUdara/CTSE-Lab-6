package com.sliit.inventory.model;

public record OrderEvent(String orderId, String item, int quantity) {
}
