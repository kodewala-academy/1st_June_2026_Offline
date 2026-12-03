package com.rapido.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rapido.entity.BookingEntity;
import com.rapido.repository.BookingRepository;
import com.rapido.request.BookingRequest;
import com.rapido.response.BookingResponse;

@Service
public class BookingService {

	@Autowired
	BookingRepository bookingRepository;

	public BookingResponse doRideBooking(BookingRequest bookingRequest) {
		System.out.println("BookingService.doRideBooking()::::::::::::::::::::::::::::::");

		BookingEntity bookingEntity = new BookingEntity();

		bookingEntity.setCustomerName(bookingRequest.getCustomerName());
		bookingEntity.setDropLocation(bookingRequest.getDropLocation());
		bookingEntity.setEstimatedFare(bookingRequest.getEstimatedFare());
		bookingEntity.setPickupLocation(bookingRequest.getPickupLocation());
		bookingEntity.setVehicleType(bookingRequest.getVehicleType());

		BookingEntity bookingEntityResponse = bookingRepository.save(bookingEntity);

		if (bookingEntityResponse.getId() > 0) {
			System.out.println(" Booking done.. and booking id is : " + bookingEntityResponse.getId());
		}

		BookingResponse response = new BookingResponse();

		response.setBookingId(bookingEntityResponse.getId() + "");
		response.setBookingStatus("CONFIRMED");
		response.setCustomerName(bookingEntityResponse.getCustomerName());

		return response;
	}

}
