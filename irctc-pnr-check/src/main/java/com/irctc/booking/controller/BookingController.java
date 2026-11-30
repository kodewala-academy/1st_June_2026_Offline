package com.irctc.booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.booking.model.Booking;

@Controller
public class BookingController {
	@PostMapping("bookTicket")
	@ResponseBody
	public String bookticket(@ModelAttribute Booking booking) 
	{
		System.out.println("From : " + booking.getFrom());
		System.out.println("TO : " + booking.getTo());
		System.out.println("Pax Name " + booking.getPaxName());
		System.out.println("Date of Booking " + booking.getDob());
		System.out.println("Train Name " + booking.getTrainName());

		return "Your ticket has been booked successfully...";
	}
}
