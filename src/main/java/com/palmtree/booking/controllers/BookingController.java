package com.palmtree.booking.controllers;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.itextpdf.text.DocumentException;
import com.palmtree.booking.constants.Constants;
import com.palmtree.booking.dtos.BookingDto;
import com.palmtree.booking.exceptions.BookingServiceException;
import com.palmtree.booking.receipt.BookingReceiptPDF;
import com.palmtree.booking.services.BookingService;
import com.palmtree.booking.ws.response.BookingResponseBody;

@Controller("/pmh")
public class BookingController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BookingController.class);

	@Autowired
	private BookingService bookingService;

	@CrossOrigin(origins = Constants.ORIGIN)
	@GetMapping(path = Constants.LIST_ALL_BOOKINGS)
	public ResponseEntity<BookingResponseBody> getAllBookings() {
		LOGGER.info("Gettng all bookingss");
		BookingResponseBody rbody = new BookingResponseBody("000", "All Bookings fetched successfully.");
		HttpStatus status = HttpStatus.OK;
		List<BookingDto> bList = null;
		try {
			bList = bookingService.findAllBookings();
		} catch (BookingServiceException e) {
			rbody = new BookingResponseBody("111", "All Bookings fetche failed.");
			LOGGER.error("Error while getting all bookingss", e);
		}
		if (null != bList) {
			rbody.setBookingDtos(bList);
			LOGGER.info("Gettng all bookings successfull.");
		}
		return new ResponseEntity<BookingResponseBody>(rbody, status);
	}

	@CrossOrigin(origins = Constants.ORIGIN)
	@GetMapping(path = Constants.VIEW_BOOKING)
	public ResponseEntity<BookingResponseBody> viewBooking(@PathVariable("id") Long id) {
		LOGGER.info("Viewing booking - {} ", id);
		BookingResponseBody rbody = new BookingResponseBody("000", "Booking viewed successfully.");
		HttpStatus status = HttpStatus.OK;
		BookingDto b = null;
		try {
			b = bookingService.findBookingById(id);
		} catch (BookingServiceException e) {
			rbody = new BookingResponseBody("112", "Booking viewed failed.");
			LOGGER.error("Error while creating product", e);
		}
		if (b != null) {
			rbody.setBookingDto(b);
			LOGGER.info("Booking view return successfully - {} ", id);
		}
		return new ResponseEntity<BookingResponseBody>(rbody, status);
	}

	@CrossOrigin(origins = Constants.ORIGIN)
	@PostMapping(path = Constants.CREATE_BOOKING)
	public ResponseEntity<BookingResponseBody> createBooking(@RequestBody BookingDto bookingDto) {
		LOGGER.info("Saving booking - {} ", bookingDto.getData());
		BookingResponseBody rbody = new BookingResponseBody("000", "Booking created successfully.");
		HttpStatus status = HttpStatus.OK;
		BookingDto b = null;
		try {
			b = bookingService.createBooking(bookingDto);
		} catch (BookingServiceException e) {
			rbody = new BookingResponseBody("113", "Booking failed.");
			LOGGER.error("Error while create booking", e);
		}
		if (null != b) {
			rbody.setBookingDto(b);
			LOGGER.info("Booking saved successfully - {} ", bookingDto.getData().getUniqueId());
		}
		return new ResponseEntity<BookingResponseBody>(rbody, status);
	}

	@CrossOrigin(origins = Constants.ORIGIN)
	@PostMapping(path = Constants.UPDATE_BOOKING)
	public ResponseEntity<BookingResponseBody> updateBooking(@RequestBody BookingDto bookingDto) {
		LOGGER.info("Updating booking - {} ", bookingDto.getData().getUniqueId());
		BookingResponseBody rbody = new BookingResponseBody("000", "Booking updated successfully.");
		HttpStatus status = HttpStatus.OK;
		BookingDto b = null;
		try {
			b = bookingService.updateBooking(bookingDto);
		} catch (BookingServiceException e) {
			rbody = new BookingResponseBody("114", "Booking updation failed.");
			LOGGER.error("Error while updating booking.", e);
		}
		if (null != b) {
			rbody.setBookingDto(b);
			LOGGER.info("Booking updated successfully - {} ", bookingDto.getData().getUniqueId());
		}
		return new ResponseEntity<BookingResponseBody>(rbody, status);
	}

	@CrossOrigin(origins = Constants.ORIGIN)
	@DeleteMapping(path = Constants.DELETE_BOOKING)
	public ResponseEntity<BookingResponseBody> deleteBooking(@PathVariable("id") Long id) {
		LOGGER.info("Deleting booking - {} ", id);
		boolean success = false;
		BookingResponseBody rbody = new BookingResponseBody("000", "Booking deleted successfully.");
		HttpStatus status = HttpStatus.OK;
		try {
			success = bookingService.deleteBookingById(id);
		} catch (BookingServiceException e) {
			success = false;
			LOGGER.error("Error while deleting booking.", e);
		}
		if (success) {
			LOGGER.info("Booking deleted successfully - {} ", id);
		} else {
			rbody = new BookingResponseBody("115", "Booking deletion failed.");
		}
		return new ResponseEntity<BookingResponseBody>(rbody, status);
	}

	@CrossOrigin(origins = Constants.ORIGIN)
	@GetMapping(path = Constants.EXPORT_RECEIPT)
	public void exportReciept(@PathVariable("id") Long id,@PathVariable("reportType")String reportType, HttpServletResponse res)
			throws IOException, DocumentException {
		try {
			BookingReceiptPDF pdf = new BookingReceiptPDF();
			BookingDto bDto = bookingService.findBookingById(id);
			bDto.setReportType(reportType);
			pdf.drawPdf(res.getOutputStream(), bDto);
		} catch (BookingServiceException e) {
			LOGGER.error("Error while export", e);
		}
	}

}
