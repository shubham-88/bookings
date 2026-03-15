package com.palmtree.booking.services;

import java.util.List;

import com.palmtree.booking.dtos.BookingDto;
import com.palmtree.booking.exceptions.BookingServiceException;

public interface BookingService {

	public String generateBookingId() throws BookingServiceException;

	public BookingDto createBooking(BookingDto booking) throws BookingServiceException;

	public List<BookingDto> findAllBookings() throws BookingServiceException;

	public BookingDto findBookingById(Long id) throws BookingServiceException;
	
	public BookingDto updateBooking(BookingDto booking)throws BookingServiceException;
	
	public boolean deleteBookingById(Long id)throws BookingServiceException;

}
