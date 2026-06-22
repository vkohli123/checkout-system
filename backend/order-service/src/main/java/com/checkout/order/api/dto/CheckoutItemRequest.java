package com.checkout.order.api.dto;
import jakarta.validation.constraints.*;
public record CheckoutItemRequest(@NotBlank String productId,@Min(1) int quantity){}
