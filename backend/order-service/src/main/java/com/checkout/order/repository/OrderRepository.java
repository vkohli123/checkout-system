package com.checkout.order.repository;
import com.checkout.order.domain.OrderEntity; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface OrderRepository extends JpaRepository<OrderEntity,String>{ Optional<OrderEntity> findByIdempotencyKey(String idempotencyKey); }
