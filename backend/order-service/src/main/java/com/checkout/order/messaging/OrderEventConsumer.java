package com.checkout.order.messaging;
import com.checkout.common.events.*; import com.checkout.order.service.OrderSagaService; import org.springframework.kafka.annotation.KafkaListener; import org.springframework.stereotype.Component;
@Component public class OrderEventConsumer {
 private final OrderSagaService service; public OrderEventConsumer(OrderSagaService s){service=s;}
 @KafkaListener(topics=Topics.INVENTORY_RESERVED,groupId="order-service") void ir(CheckoutEvent e){service.inventoryReserved(e);}
 @KafkaListener(topics=Topics.INVENTORY_REJECTED,groupId="order-service") void ij(CheckoutEvent e){service.inventoryRejected(e);}
 @KafkaListener(topics=Topics.PAYMENT_COMPLETED,groupId="order-service") void pc(CheckoutEvent e){service.paymentCompleted(e);}
 @KafkaListener(topics=Topics.PAYMENT_FAILED,groupId="order-service") void pf(CheckoutEvent e){service.paymentFailed(e);}
}
