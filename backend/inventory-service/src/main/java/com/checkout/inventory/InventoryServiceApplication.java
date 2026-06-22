package com.checkout.inventory; import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication(scanBasePackages={"com.checkout.inventory","com.checkout.common"}) public class InventoryServiceApplication{public static void main(String[] a){SpringApplication.run(InventoryServiceApplication.class,a);}}
