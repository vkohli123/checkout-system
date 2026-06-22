package com.checkout.order.service;
import com.checkout.common.events.*; import com.checkout.order.api.dto.*; import com.checkout.order.domain.*; import com.checkout.order.repository.*;
import org.springframework.kafka.core.KafkaTemplate; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal; import java.util.*;
@Service
public class OrderSagaService {
 private final OrderRepository orders; private final OrderEventRepository events; private final KafkaTemplate<String,CheckoutEvent> kafka;
 public OrderSagaService(OrderRepository orders,OrderEventRepository events,KafkaTemplate<String,CheckoutEvent> kafka){this.orders=orders;this.events=events;this.kafka=kafka;}
 @Transactional public OrderEntity checkout(CheckoutRequest r,String corr){
  return orders.findByIdempotencyKey(r.idempotencyKey()).orElseGet(()->{
   OrderEntity o=new OrderEntity("ord_"+UUID.randomUUID(),r.userId(),r.idempotencyKey());
   for(var i:r.items()) o.addItem(new OrderItemEntity(i.productId(),i.quantity(),price(i.productId())));
   orders.save(o); log(o.id,"ORDER_CREATED","Order accepted",corr);
   var payload=o.items.stream().map(i->new OrderItemPayload(i.productId,i.quantity,i.price)).toList();
   kafka.send(Topics.ORDER_CREATED,o.id,CheckoutEvent.of(Topics.ORDER_CREATED,o.id,o.userId,corr,o.idempotencyKey,o.totalAmount,payload,Map.of("last4",r.paymentMethod().last4())));
   return o;
  });
 }
 @Transactional public void inventoryReserved(CheckoutEvent e){orders.findById(e.orderId()).ifPresent(o->{o.status(OrderStatus.INVENTORY_RESERVED,null);log(o.id,"INVENTORY_RESERVED","Inventory reserved",e.correlationId());});}
 @Transactional public void inventoryRejected(CheckoutEvent e){orders.findById(e.orderId()).ifPresent(o->{o.status(OrderStatus.CANCELLED,"Inventory rejected");log(o.id,"INVENTORY_REJECTED","Cancelled",e.correlationId());publishFinal(Topics.ORDER_CANCELLED,o,e);});}
 @Transactional public void paymentCompleted(CheckoutEvent e){orders.findById(e.orderId()).ifPresent(o->{o.status(OrderStatus.CONFIRMED,null);log(o.id,"PAYMENT_COMPLETED","Payment completed",e.correlationId());log(o.id,"ORDER_CONFIRMED","Order confirmed",e.correlationId());publishFinal(Topics.ORDER_CONFIRMED,o,e);});}
 @Transactional public void paymentFailed(CheckoutEvent e){orders.findById(e.orderId()).ifPresent(o->{o.status(OrderStatus.CANCELLED,e.metadata().getOrDefault("reason","Payment failed"));log(o.id,"PAYMENT_FAILED","Payment failed",e.correlationId());log(o.id,"ORDER_CANCELLED","Order cancelled",e.correlationId());publishFinal(Topics.ORDER_CANCELLED,o,e);});}
 private void publishFinal(String topic,OrderEntity o,CheckoutEvent base){kafka.send(topic,o.id,CheckoutEvent.of(topic,o.id,o.userId,base.correlationId(),o.idempotencyKey,o.totalAmount,base.items(),Map.of("status",o.status.name())));}
 private void log(String orderId,String type,String msg,String corr){events.save(new OrderEventEntity(orderId,type,msg,corr));}
 private BigDecimal price(String p){return switch(p){case "prod_1"->new BigDecimal("129.00");case "prod_2"->new BigDecimal("249.00");case "prod_3"->new BigDecimal("79.00");default->new BigDecimal("49.00");};}
}
