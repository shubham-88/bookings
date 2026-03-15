package com.palmtree.booking.ws.response;

import java.util.ArrayList;
import java.util.List;

import com.palmtree.booking.dtos.BookingDto;

public class BookingResponseBody {
	
	private String code;
	
	private String message;
	
	private BookingDto  bookingDto;
	
	private List<BookingDto> bookingDtos = new ArrayList<BookingDto>();
	
	public BookingResponseBody(String code, String message) {
		super();
		this.code = code;
		this.message = message;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public BookingDto getBookingDto() {
		return bookingDto;
	}

	public void setBookingDto(BookingDto bookingDto) {
		this.bookingDto = bookingDto;
	}

	public List<BookingDto> getBookingDtos() {
		return bookingDtos;
	}

	public void setBookingDtos(List<BookingDto> bookingDtos) {
		this.bookingDtos = bookingDtos;
	}

}
