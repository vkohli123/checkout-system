package com.checkout.order.repository;
import com.checkout.order.domain.OrderEventEntity; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface OrderEventRepository extends JpaRepository<OrderEventEntity,Long>{ List<OrderEventEntity> findByOrderIdOrderByCreatedAtAsc(String orderId); }
