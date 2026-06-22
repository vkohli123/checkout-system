package com.checkout.order;
import com.checkout.common.events.CheckoutEvent; import com.checkout.order.api.dto.*; import com.checkout.order.repository.*; import com.checkout.order.service.OrderSagaService;
import org.junit.jupiter.api.Test; import org.springframework.kafka.core.KafkaTemplate; import java.util.*; import static org.assertj.core.api.Assertions.*; import static org.mockito.Mockito.*;
class OrderSagaServiceTest {
 @Test void createsOrderAndPublishesEvent(){var orders=mock(OrderRepository.class); var events=mock(OrderEventRepository.class); KafkaTemplate<String,CheckoutEvent> kafka=mock(KafkaTemplate.class); when(orders.findByIdempotencyKey("idem")).thenReturn(Optional.empty()); when(orders.save(any())).thenAnswer(i->i.getArgument(0)); var svc=new OrderSagaService(orders,events,kafka); var o=svc.checkout(new CheckoutRequest("user_123",List.of(new CheckoutItemRequest("prod_1",2)),new PaymentMethodRequest("CARD","4242"),"idem"),"corr"); assertThat(o.totalAmount).isEqualByComparingTo("258.00"); verify(kafka).send(eq("order.created"),eq(o.id),any());}
}
