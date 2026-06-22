package com.checkout.order.domain;
import com.checkout.common.events.OrderStatus;
import jakarta.persistence.*;
import java.math.BigDecimal; import java.time.Instant; import java.util.*;
@Entity @Table(name="orders",indexes=@Index(name="uk_order_idem",columnList="idempotency_key",unique=true))
public class OrderEntity {
 @Id public String id; public String userId; public BigDecimal totalAmount=BigDecimal.ZERO;
 @Enumerated(EnumType.STRING) public OrderStatus status=OrderStatus.CREATED;
 public String idempotencyKey; public String failureReason; public Instant createdAt=Instant.now(); public Instant updatedAt=Instant.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER) public List<OrderItemEntity> items=new ArrayList<>();
 protected OrderEntity(){} public OrderEntity(String id,String userId,String key){this.id=id;this.userId=userId;this.idempotencyKey=key;}
 public void addItem(OrderItemEntity i){i.order=this;items.add(i);totalAmount=totalAmount.add(i.price.multiply(BigDecimal.valueOf(i.quantity)));updatedAt=Instant.now();}
 public void status(OrderStatus s,String reason){status=s;failureReason=reason;updatedAt=Instant.now();}
}
