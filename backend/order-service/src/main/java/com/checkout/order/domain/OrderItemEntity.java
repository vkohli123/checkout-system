package com.checkout.order.domain;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="order_items")
public class OrderItemEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String productId; public int quantity; public BigDecimal price;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id") public OrderEntity order;
 protected OrderItemEntity(){} public OrderItemEntity(String p,int q,BigDecimal price){this.productId=p;this.quantity=q;this.price=price;}
}
