package com.irctc.booking.service;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.irctc.booking.entity.BookingEntity;
import com.irctc.booking.repository.BookingRepository;
import com.irctc.booking.request.BookingRequest;
import com.irctc.booking.response.BookingResponse;

@Service
public class BookingService {

	@Autowired
	BookingRepository bookingRepository;

	public BookingResponse bookTicket(BookingRequest bookingRequest) {
		BookingEntity bookingEntity = new BookingEntity();

		bookingEntity.setBookingClass(bookingRequest.getBookingClass());
		bookingEntity.setFrom(bookingRequest.getFrom());
		bookingEntity.setTo(bookingRequest.getTo());
		bookingEntity.setName(bookingRequest.getName());
		bookingEntity.setDoj(bookingRequest.getDoj());

		bookingEntity.setPnr(generatePNR());

		BookingEntity response = bookingRepository.save(bookingEntity);
		BookingResponse bookingResponse = new BookingResponse();
		if (response.getBookingId() > 0) {
			bookingResponse.setBookingDetails("You Booking is confirmed. PNR : " + response.getPnr());
			bookingResponse.setMessage("CONFIRMED");
			bookingResponse.setResponseCode("200");
		}
		return bookingResponse;

	}

	private long generatePNR() {
		SecureRandom random = new SecureRandom();
		long number = 1_000_000_000L + (long) (random.nextDouble() * 9_000_000_000L);

		return number;
	}

}
