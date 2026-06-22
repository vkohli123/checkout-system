package com.checkout.order.domain;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="order_events")
public class OrderEventEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String orderId; public String eventType; public String message; public String correlationId; public Instant createdAt=Instant.now();
 protected OrderEventEntity(){} public OrderEventEntity(String o,String e,String m,String c){orderId=o;eventType=e;message=m;correlationId=c;}
}
