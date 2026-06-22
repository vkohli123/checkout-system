package com.checkout.common.kafka;
import com.checkout.common.events.CheckoutEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.*;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.support.serializer.*;
import java.util.*;
@Configuration
public class KafkaJsonConfig {
  @Bean ProducerFactory<String,CheckoutEvent> producerFactory(KafkaProperties p){
    Map<String,Object> c=new HashMap<>(p.buildProducerProperties(null));
    c.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,StringSerializer.class);
    c.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,JsonSerializer.class);
    c.put(JsonSerializer.ADD_TYPE_INFO_HEADERS,false);
    return new DefaultKafkaProducerFactory<>(c);
  }
  @Bean KafkaTemplate<String,CheckoutEvent> kafkaTemplate(ProducerFactory<String,CheckoutEvent> pf){return new KafkaTemplate<>(pf);}
  @Bean ConsumerFactory<String,CheckoutEvent> consumerFactory(KafkaProperties p){
    Map<String,Object> c=new HashMap<>(p.buildConsumerProperties(null));
    c.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,StringDeserializer.class);
    c.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,JsonDeserializer.class);
    c.put(JsonDeserializer.TRUSTED_PACKAGES,"com.checkout.common.events");
    c.put(JsonDeserializer.VALUE_DEFAULT_TYPE,CheckoutEvent.class.getName());
    c.put(JsonDeserializer.USE_TYPE_INFO_HEADERS,false);
    return new DefaultKafkaConsumerFactory<>(c);
  }
  @Bean ConcurrentKafkaListenerContainerFactory<String,CheckoutEvent> kafkaListenerContainerFactory(ConsumerFactory<String,CheckoutEvent> cf){
    var f=new ConcurrentKafkaListenerContainerFactory<String,CheckoutEvent>(); f.setConsumerFactory(cf); return f;
  }
  @Bean NewTopic t1(){return new NewTopic("order.created",3,(short)1);}
  @Bean NewTopic t2(){return new NewTopic("inventory.reserved",3,(short)1);}
  @Bean NewTopic t3(){return new NewTopic("inventory.rejected",3,(short)1);}
  @Bean NewTopic t4(){return new NewTopic("payment.completed",3,(short)1);}
  @Bean NewTopic t5(){return new NewTopic("payment.failed",3,(short)1);}
  @Bean NewTopic t6(){return new NewTopic("order.confirmed",3,(short)1);}
  @Bean NewTopic t7(){return new NewTopic("order.cancelled",3,(short)1);}
  @Bean NewTopic t8(){return new NewTopic("notification.sent",3,(short)1);}
}
