package com.checkout.order.api.dto;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.util.*;
public record CheckoutRequest(@NotBlank String userId,@NotEmpty List<@Valid CheckoutItemRequest> items,@Valid PaymentMethodRequest paymentMethod,@NotBlank String idempotencyKey){}
