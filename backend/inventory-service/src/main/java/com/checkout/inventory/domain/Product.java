package com.checkout.inventory.domain; import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="products") public class Product{
 @Id public String id; public String name; public String description; public BigDecimal price; public int stockQuantity; public String imageUrl; public Instant createdAt=Instant.now(); public Instant updatedAt=Instant.now(); @Version public long version;
 protected Product(){} public Product(String id,String n,String d,BigDecimal p,int q,String img){this.id=id;name=n;description=d;price=p;stockQuantity=q;imageUrl=img;}
 public boolean reserve(int q){if(stockQuantity<q)return false;stockQuantity-=q;updatedAt=Instant.now();return true;} public void release(int q){stockQuantity+=q;updatedAt=Instant.now();}
}
