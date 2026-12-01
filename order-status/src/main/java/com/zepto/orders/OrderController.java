package com.zepto.orders;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.zepto.orders.response.OrderStatusResponse;

@Controller
public class OrderController {

	@GetMapping("orderStatus")
	public String orderStatus(@RequestParam("orderID") String orderId, Model model) {
		System.out.println(" Received request for order : " + orderId);

		OrderStatusResponse orderStatusResponse = new OrderStatusResponse();
		orderStatusResponse.setMessage("Your order has been delivered");
		orderStatusResponse.setOrderId(orderId);
		orderStatusResponse.setOrderNumber(orderId);
		orderStatusResponse.setOrderStatus("Delivered");
		orderStatusResponse.setPaymentStatus("PAID");

		model.addAttribute("orderResponse", orderStatusResponse);

		return "order-status"; // --> /WEB-INF/views/order-status.jsp
	}

}
