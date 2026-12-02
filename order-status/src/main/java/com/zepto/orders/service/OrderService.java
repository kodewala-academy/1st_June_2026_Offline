package com.zepto.orders.service;

import org.springframework.stereotype.Service;

import com.zepto.orders.response.OrderStatusResponse;

@Service
public class OrderService {
	public OrderStatusResponse getOrderStatus(String orderId) {
		System.out.println("OrderService.getOrderStatus()  and order id " + orderId);

		OrderStatusResponse orderStatusResponse = new OrderStatusResponse();
		orderStatusResponse.setMessage("Your order has been delivered");
		orderStatusResponse.setOrderId(orderId);
		orderStatusResponse.setOrderNumber(orderId);
		orderStatusResponse.setOrderStatus("Delivered");
		orderStatusResponse.setPaymentStatus("PAID");

		return orderStatusResponse;
	}
}
