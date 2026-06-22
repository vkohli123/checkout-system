package com.checkout.common.events;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
public record CheckoutEvent(String eventId,String eventType,String orderId,String userId,String correlationId,String idempotencyKey,BigDecimal amount,List<OrderItemPayload> items,Map<String,String> metadata,Instant occurredAt){
  public static CheckoutEvent of(String type,String orderId,String userId,String correlationId,String idem,BigDecimal amount,List<OrderItemPayload> items,Map<String,String> metadata){
    return new CheckoutEvent(UUID.randomUUID().toString(),type,orderId,userId,correlationId,idem,amount,items==null?List.of():items,metadata==null?Map.of():metadata,Instant.now());
  }
}
