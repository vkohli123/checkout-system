package com.checkout.order.api.dto;
import jakarta.validation.constraints.*;
public record PaymentMethodRequest(@NotBlank String type,@Pattern(regexp="^[0-9]{4}$") String last4){}
