package com.checkout.order;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication(scanBasePackages={"com.checkout.order","com.checkout.common"})
public class OrderServiceApplication { public static void main(String[] args){SpringApplication.run(OrderServiceApplication.class,args);} }
