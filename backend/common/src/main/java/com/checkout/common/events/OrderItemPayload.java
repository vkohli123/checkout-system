package com.checkout.common.events;
import java.math.BigDecimal;
public record OrderItemPayload(String productId, int quantity, BigDecimal price) {}
