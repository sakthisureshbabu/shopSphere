package com.shopsphere_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.shopsphere_backend.service.OrderService;

@SpringBootApplication
public class ShopsphereBackendApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ShopsphereBackendApplication.class, args);

		OrderService orderService = context.getBean(OrderService.class);
		orderService.placeOrder();

		// OrderService beanOne = context.getBean(OrderService.class);
		// OrderService beanTwo = context.getBean(OrderService.class);
		// beanOne.getProducts();

		// System.out.println(beanOne == beanTwo);

		// Other approaches
		// PaymentGateway gateway = context.getBean(PaymentGateway.class, args);
		// PaymentGateway gateway = context.getBean("paymentGateway", PaymentGateway.class);
	}
}